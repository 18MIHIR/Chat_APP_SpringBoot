package com.aichat.service;

import com.aichat.model.Conversation;
import com.aichat.repository.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationService {

    private final ConversationRepository conversationRepository;

    public Conversation createConversation(String title) {
        String resolvedTitle = (title == null || title.isBlank()) ? "New Conversation" : title.trim();
        Conversation conversation = Conversation.builder().title(resolvedTitle).build();
        return conversationRepository.save(conversation);
    }

    public List<Conversation> listConversations() {
        return conversationRepository.findAllByOrderByUpdatedAtDesc();
    }

    public Conversation getConversation(Long id) {
        return conversationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found"));
    }
}
