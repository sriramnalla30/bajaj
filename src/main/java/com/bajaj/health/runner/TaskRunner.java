package com.bajaj.health.runner;

import com.bajaj.health.model.WebhookResponse;
import com.bajaj.health.service.BajajService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TaskRunner implements CommandLineRunner {

    @Autowired
    private BajajService bajajService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting Bajaj Health Task...");

        try {
            // Step 1: Generate Webhook
            System.out.println("Generating Webhook...");
            WebhookResponse webhookResponse = bajajService.generateWebhook();
            System.out.println("Received Webhook URL: " + webhookResponse.getWebhookUrl());
            System.out.println("Received Access Token: " + webhookResponse.getAccessToken());

            // Step 2: Prepare SQL Solution
            // Question: For every department, calculate the average age of individuals with salaries exceeding ₹70,000, 
            // and produce a concatenated string containing at most 10 of their names.
            String sqlSolution = "WITH RankedEmployees AS (" +
                    "    SELECT " +
                    "        department, " +
                    "        name, " +
                    "        age, " +
                    "        ROW_NUMBER() OVER (PARTITION BY department ORDER BY name) as rn " +
                    "    FROM " +
                    "        Employee " +
                    "    WHERE " +
                    "        salary > 70000 " +
                    ") " +
                    "SELECT " +
                    "    department AS DEPARTMENT_NAME, " +
                    "    AVG(age) AS AVERAGE_AGE, " +
                    "    GROUP_CONCAT(name SEPARATOR ', ') AS EMPLOYEE_LIST " +
                    "FROM " +
                    "    RankedEmployees " +
                    "WHERE " +
                    "    rn <= 10 " +
                    "GROUP BY " +
                    "    department";

            // Step 3: Submit Solution
            System.out.println("Submitting Solution...");
            bajajService.submitSolution(webhookResponse.getWebhookUrl(), webhookResponse.getAccessToken(), sqlSolution);
            System.out.println("Task Completed Successfully.");

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
