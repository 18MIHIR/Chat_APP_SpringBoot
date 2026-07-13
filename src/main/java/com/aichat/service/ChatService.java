package com.aichat.service;

import com.aichat.dto.ChatRequest;
import com.aichat.dto.ChatResponse;
import com.aichat.model.ChatMessage;
import com.aichat.model.Conversation;
import com.aichat.repository.ChatMessageRepository;
import com.aichat.repository.ConversationRepository;
import com.aichat.util.PromptBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final GeminiService geminiService;
    private final PromptBuilder promptBuilder;
    private final ConversationRepository conversationRepository;
    private final ChatMessageRepository chatMessageRepository;

    @Transactional
    public ChatResponse processMessage(ChatRequest request) {
        String prompt = promptBuilder.build(request.getMessage());
        String aiResponse = geminiService.generateResponse(prompt);

        Conversation conversation = resolveConversation(request.getConversationId());

        ChatMessage chatMessage = ChatMessage.builder()
                .prompt(request.getMessage())
                .response(aiResponse)
                .build();
        conversation.addMessage(chatMessage);
        chatMessageRepository.save(chatMessage);

        return ChatResponse.builder()
                .response(aiResponse)
                .timestamp(Instant.now())
                .build();
    }

    private Conversation resolveConversation(Long conversationId) {
        if (conversationId == null) {
            return conversationRepository.findAll().stream()
                    .findFirst()
                    .orElseGet(() -> conversationRepository.save(Conversation.builder().title("New Conversation").build()));
        }

        return conversationRepository.findById(conversationId)
                .orElseGet(() -> conversationRepository.save(Conversation.builder().id(conversationId).title("Conversation " + conversationId).build()));
    }
}
