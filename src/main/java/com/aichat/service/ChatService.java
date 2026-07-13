package com.aichat.service;

import com.aichat.dto.ChatRequest;
import com.aichat.dto.ChatResponse;
import com.aichat.util.PromptBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final GeminiService geminiService;
    private final PromptBuilder promptBuilder;

    public ChatResponse processMessage(ChatRequest request) {
        String prompt = promptBuilder.build(request.getMessage());
        String aiResponse = geminiService.generateResponse(prompt);

        return ChatResponse.builder()
                .response(aiResponse)
                .timestamp(Instant.now())
                .build();
    }
}
