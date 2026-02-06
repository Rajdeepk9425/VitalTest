package com.example.qualifier.qualifier;

import org.springframework.boot.CommandLineRunner;

import service.WebhookService;

public class StartupRunner implements CommandLineRunner {
	
	private final WebhookService webhookService;
	
	public StartupRunner(WebhookService webhookService) {
		this.webhookService = webhookService ;
	}
	
	@Override
	public void run(String... args) {
		webhookService.process();
		
	}

}
