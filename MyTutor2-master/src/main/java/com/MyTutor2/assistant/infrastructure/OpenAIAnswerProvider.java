package com.MyTutor2.assistant.infrastructure;

import com.MyTutor2.assistant.domain.AnswerProvider;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ChatBotAPI_5
@Service
public class OpenAIAnswerProvider implements AnswerProvider {

    private OpenAIAPIConfig openAIAPIConfig;

    private final RestClient.Builder restClientBuilder;
    private RestClient restClient;

    public OpenAIAnswerProvider(RestClient.Builder restClientBuilder, OpenAIAPIConfig openAIAPIConfig) {
        this.restClientBuilder = restClientBuilder;
        this.openAIAPIConfig = openAIAPIConfig;
    }


    @Override
    public String answer(String prompt) {

        // Create a map representing the message: {"role": "user", "content": PROMPT}
        Map<String, Object> messageContent = new HashMap<>();
        messageContent.put("role", "user");
        messageContent.put("content", prompt);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", openAIAPIConfig.getModel()); // give him the model that we want to use. They have multiple models
        requestBody.put("messages", List.of(messageContent));  //give him the whole chat history. In our case List of one message.

        try {
            this.restClient = restClientBuilder
                    .baseUrl(openAIAPIConfig.getApiUrl()) // we build this restClient with this URL. Each request will go exactly to this URL
                    .build();

            var response = restClient
                    .post() //create a post request to the URL
                    .contentType(MediaType.APPLICATION_JSON) // that what I send you is a JSON
                    // Authorization mean this user can use this endpoint
                    .header("Authorization", "Bearer " + openAIAPIConfig.getApiKey())
                    //the body that we are sending
                    .body(requestBody) //the body is the data that I'm sending and teh header is meta-data
                    .retrieve()
                    .body(Map.class); //convert the body(of teh response) in to a map

            if (response != null) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    if (message != null) {
                        String responseToTheQuestion = (String) message.get("content");
                        return responseToTheQuestion;
                    }
                }
            }

            return "We are really sorry, There seems to be a problem with TutorBot! Please come back later";
        } catch (Exception e) {
            e.printStackTrace();
            return "An error occurred while processing your request: " + e.getMessage();
        }
    }
}
