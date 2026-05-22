//package com.traveloop.service.impl;
//
//import com.openai.client.OpenAIClient;
//import com.openai.models.responses.ResponseCreateParams;
//import com.traveloop.service.AIService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class AIServiceImpl implements AIService {
//
//    private final OpenAIClient openAIClient;
//
//    @Autowired
//    public AIServiceImpl(OpenAIClient openAIClient) {
//        this.openAIClient = openAIClient;
//    }
//
//    @Override
//    public String generateTripPlan(String prompt) {
//
//        String finalPrompt =
//                "You are a travel planner AI. Create a detailed day-by-day trip plan for: "
//                        + prompt;
//
//        var params = ResponseCreateParams.builder()
//                .model("gpt-4o-mini")
//                .input(finalPrompt)
//                .build();
//
//        return openAIClient.responses()
//                .create(params)
//                .output()
//                .get(0)
//                .content()
//                .get(0)
//                .text();
//    }
//}

package com.traveloop.service.impl;

import com.traveloop.service.AIService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AIServiceImpl implements AIService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String generateTripPlan(String prompt) {

        String url = "https://api.openai.com/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        String body = """
        {
          "model": "gpt-4o-mini",
          "messages": [
            {
              "role": "system",
              "content": "You are a travel planner AI"
            },
            {
              "role": "user",
              "content": "%s"
            }
          ]
        }
        """.formatted(prompt);

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                url,
                request,
                Map.class
        );

        Map choices = (Map) ((java.util.List<?>) response.getBody().get("choices")).get(0);
        Map message = (Map) choices.get("message");

        return message.get("content").toString();
    }
}