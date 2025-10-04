package com.example315;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Objects;

public class SimpleApiClient {

    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";
    private static final RestTemplate restTemplate = new RestTemplate();
    private static final StringBuilder code = new StringBuilder();

    public static void main(String[] args) {
        // 1. GET - получить пользователей и session id
        System.out.println("1. GET запрос...");
        ResponseEntity<Map[]> getResponse = restTemplate.getForEntity(BASE_URL,
                Map[].class);
        String sessionId = Objects.requireNonNull(getResponse.getHeaders()
                        .getFirst("Set-Cookie"))
                .split(";")[0];
        System.out.println("Session: " + sessionId);

        // 2. POST - создать пользователя
        System.out.println("2. POST запрос...");
        Map<String, Object> user = Map.of("id", 3,
                "name", "James",
                "lastName", "Brown",
                "age", 30);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Cookie", sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> postRequest = new HttpEntity<>(user, headers);
        ResponseEntity<String> postResponse = restTemplate.postForEntity(BASE_URL,
                postRequest,
                String.class);
        code.append(postResponse.getBody());
        System.out.println("Code part 1: " + postResponse.getBody());

        // 3. PUT - обновить пользователя
        System.out.println("3. PUT запрос...");
        Map<String, Object> updatedUser = Map.of("id", 3,
                "name", "Thomas",
                "lastName", "Shelby",
                "age", 35);
        HttpEntity<Map<String, Object>> putRequest = new HttpEntity<>(updatedUser, headers);
        ResponseEntity<String> putResponse = restTemplate.exchange(BASE_URL,
                HttpMethod.PUT,
                putRequest,
                String.class);
        code.append(putResponse.getBody());
        System.out.println("Code part 2: " + putResponse.getBody());

        // 4. DELETE - удалить пользователя
        System.out.println("4. DELETE запрос...");
        HttpEntity<Void> deleteRequest = new HttpEntity<>(headers);
        ResponseEntity<String> deleteResponse = restTemplate.exchange(BASE_URL + "/3",
                HttpMethod.DELETE,
                deleteRequest,
                String.class);
        code.append(deleteResponse.getBody());
        System.out.println("Code part 3: " + deleteResponse.getBody());

        System.out.println("FINAL CODE: " + code);
    }
}