package service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.qualifier.dto.AnswerRequest;
import com.example.qualifier.dto.WebhookRequest;
import com.example.qualifier.dto.WebhookResponse;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void process() {
        String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        WebhookRequest request = new WebhookRequest();
        request.name = "John Doe";
        request.regNo = "REG12347";
        request.email = "john@example.com";

        WebhookResponse response = restTemplate.postForObject(generateUrl, request, WebhookResponse.class);
        assert response != null;

        String finalSqlQuery =
                "SELECT d.Department_Name, MAX(p.Amount) AS Salary, " +
                "CONCAT(e.First_Name, ' ', e.Last_Name) AS Employee_Name, " +
                "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS Age " +
                "FROM Employee e " +
                "JOIN Department d ON e.Department_ID = d.Department_ID " +
                "JOIN Payments p ON e.Emp_ID = p.Emp_ID " +
                "WHERE DAY(p.Payment_Time) <> 1 " +
                "GROUP BY d.Department_ID, d.Department_Name, e.Emp_ID " +
                "ORDER BY d.Department_ID DESC;";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + response.accessToken);

        HttpEntity<AnswerRequest> entity = new HttpEntity<>(new AnswerRequest(finalSqlQuery), headers);

        restTemplate.postForEntity(response.webhookUrl, entity, String.class);
    }
}