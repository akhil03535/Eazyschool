package com.eazybytes.eazyschool.service;

import com.google.genai.Client;
//import com.google.genai.models.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String SYSTEM_PROMPT = """
    You are EazySchool AI Assistant.

    Answer questions about:

    - Educational Programs
    - Meditation Classes
    - Games Program in a Week
    - Development Programs
    - Best Music Classes
    - Painting Programs

    Be helpful, friendly and concise.

    If a user asks about courses, explain them clearly.

    If a user asks unrelated questions, answer normally but encourage learning.

    Always behave like an educational assistant for EazySchool.
    """;

    public String ask(String userMessage) {

    String finalPrompt = SYSTEM_PROMPT +
            "\n\nStudent Question: " + userMessage;

    Client client = Client.builder()
            .apiKey(apiKey)
            .build();

    String response = client.models.generateContent(
            "gemini-2.5-flash",
            finalPrompt,   // ← Prompt goes here
            null
    ).text();

    return response;
}
}