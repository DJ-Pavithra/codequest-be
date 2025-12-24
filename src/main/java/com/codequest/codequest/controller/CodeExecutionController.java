
package com.codequest.codequest.controller;

import java.util.Base64;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/code")
@CrossOrigin(origins = "http://localhost:3000")
public class CodeExecutionController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/execute")
    public ResponseEntity<?> executeCode(@RequestBody Map<String, Object> request) {
        String code = (String) request.get("code");
        String stdin = (String) request.get("stdin");

        if (code == null || code.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "source_code cannot be blank"));
        }

        // Base64 encode the source_code and stdin
        String encodedCode = Base64.getEncoder().encodeToString(code.getBytes());
        String encodedStdin = stdin != null ? Base64.getEncoder().encodeToString(stdin.getBytes()) : "";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-RapidAPI-Key", "45c8383939msh66e76ccefcaace3p104af9jsnc5416f5c76df"); // replace with your RapidAPI key
        headers.set("X-RapidAPI-Host", "judge0-ce.p.rapidapi.com");

        Map<String, Object> body = Map.of(
            "language_id", 71,  // Python 3 Judge0 ID
            "source_code", encodedCode,
            "stdin", encodedStdin
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        String url = "https://judge0-ce.p.rapidapi.com/submissions?base64_encoded=true&wait=false&fields=*";

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }

    }
}
