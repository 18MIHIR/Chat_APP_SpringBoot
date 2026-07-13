package com.aichat.service;

import com.aichat.dto.ChatRequest;
import com.aichat.model.ChatMessage;
import com.aichat.model.Conversation;
import com.aichat.repository.ChatMessageRepository;
import com.aichat.repository.ConversationRepository;
import com.aichat.util.PromptBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

    @Mock
    private GeminiService geminiService;

    @Mock
    private PromptBuilder promptBuilder;

    @Mock
    private ConversationRepository conversationRepository;

    @Mock
    private ChatMessageRepository chatMessageRepository;

    @InjectMocks
    private ChatService chatService;

    @Test
    void processMessage_savesMessageIntoConversation() {
        given(promptBuilder.build("Explain HashMap")).willReturn("prompt");
        given(geminiService.generateResponse("prompt")).willReturn("HashMap explanation");
        given(conversationRepository.findAll()).willReturn(List.of());
        given(conversationRepository.save(any(Conversation.class))).willAnswer(invocation -> invocation.getArgument(0));
        given(chatMessageRepository.save(any(ChatMessage.class))).willAnswer(invocation -> invocation.getArgument(0));

        ChatRequest request = new ChatRequest("Explain HashMap");
        var response = chatService.processMessage(request);

        assertThat(response.getResponse()).isEqualTo("HashMap explanation");
        verify(conversationRepository).save(any(Conversation.class));
        verify(chatMessageRepository).save(any(ChatMessage.class));
    }

    @Test
    void processMessage_withConversationId_attachesMessageToThatConversation() {
        given(promptBuilder.build("Explain HashMap")).willReturn("prompt");
        given(geminiService.generateResponse("prompt")).willReturn("HashMap explanation");
        Conversation conversation = Conversation.builder().id(7L).title("Java Basics").build();
        given(conversationRepository.findById(7L)).willReturn(Optional.of(conversation));
        given(chatMessageRepository.save(any(ChatMessage.class))).willAnswer(invocation -> invocation.getArgument(0));

        ChatRequest request = new ChatRequest("Explain HashMap");
        request.setConversationId(7L);
        var response = chatService.processMessage(request);

        assertThat(response.getResponse()).isEqualTo("HashMap explanation");
        assertThat(conversation.getMessages()).hasSize(1);
        verify(chatMessageRepository).save(any(ChatMessage.class));
    }
}
