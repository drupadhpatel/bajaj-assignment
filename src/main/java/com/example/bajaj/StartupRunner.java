package com.example.bajaj;

import com.example.bajaj.dto.GenerateWebhookResponse;
import com.example.bajaj.service.WebhookService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {
	private final WebhookService webhookService;

	public StartupRunner(WebhookService webhookService) {
		this.webhookService = webhookService;
	}

	@Override
	public void run(ApplicationArguments args) {
		GenerateWebhookResponse response = webhookService.generateWebhook();
		if (response == null || response.getWebhook() == null || response.getAccessToken() == null) {
			return;
		}
		String sql =
				"SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME,\n" +
				"       (SELECT COUNT(*) FROM EMPLOYEE e2\n" +
				"        WHERE e2.DEPARTMENT = e.DEPARTMENT AND e2.DOB > e.DOB) AS YOUNGER_EMPLOYEES_COUNT\n" +
				"FROM EMPLOYEE e\n" +
				"JOIN DEPARTMENT d ON d.DEPARTMENT_ID = e.DEPARTMENT\n" +
				"ORDER BY e.EMP_ID DESC";
		webhookService.postFinalQuery(response.getWebhook(), response.getAccessToken(), sql);
	}
}


