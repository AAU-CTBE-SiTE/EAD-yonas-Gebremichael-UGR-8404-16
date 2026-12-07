package com.craft.ai_service.controller;

import com.mongodb.client.MongoClient;
import org.bson.Document;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final MongoClient mongoClient;
    private final RestClient restClient = RestClient.create("http://localhost:11434");

    public AiController(MongoClient mongoClient) {
        this.mongoClient = mongoClient;
    }

    @PostMapping("/ask")
    public Map<String, Object> ask(@RequestBody Map<String, String> request) {
        String question = request.getOrDefault("question", "Who orders what?");

        // 1. Read customers and orders directly from MongoDB
        List<String> customers = new ArrayList<>();
        for (Document doc : mongoClient.getDatabase("customer_db").getCollection("customers").find()) {
            customers.add("ID=" + doc.get("_id") + ", Name=" + doc.getString("name") + ", Email=" + doc.getString("email"));
        }

        List<String> orders = new ArrayList<>();
        for (Document doc : mongoClient.getDatabase("order_db").getCollection("orders").find()) {
            orders.add("OrderID=" + doc.get("_id") + ", CustomerID=" + doc.get("customerId")
                    + ", Product=" + doc.getString("product") + ", Amount=" + doc.get("amount"));
        }

        String prompt = "You are a helpful assistant. Answer the question based ONLY on this database data.\n\n"
                + "Customers:\n" + String.join("\n", customers) + "\n\n"
                + "Orders:\n" + String.join("\n", orders) + "\n\n"
                + "Question: " + question + "\nAnswer concisely:";

        // 2. Call local Ollama API
        Map<?, ?> ollamaResponse = restClient.post()
                .uri("/api/generate")
                .body(Map.of(
                        "model", "qwen2.5:0.5b",
                        "prompt", prompt,
                        "stream", false
                ))
                .retrieve()
                .body(Map.class);

        String answer = ollamaResponse != null ? String.valueOf(ollamaResponse.get("response")) : "No response";
        return Map.of("question", question, "answer", answer);
    }
}