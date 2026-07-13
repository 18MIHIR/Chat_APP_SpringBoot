package com.aichat.controller;

import com.aichat.model.Conversation;
import com.aichat.service.ConversationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ConversationController.class)
class ConversationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ConversationService conversationService;

    @Test
    void createConversation_returnsCreatedConversation() throws Exception {
        Conversation conversation = new Conversation();
        conversation.setId(1L);
        conversation.setTitle("Java Basics");
        conversation.setCreatedAt(Instant.parse("2026-07-13T15:00:00Z"));
        conversation.setUpdatedAt(conversation.getCreatedAt());

        when(conversationService.createConversation(anyString())).thenReturn(conversation);

        mockMvc.perform(post("/api/conversations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Java Basics\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java Basics"));
    }

    @Test
    void listConversations_returnsConversationList() throws Exception {
        Conversation conversation = new Conversation();
        conversation.setId(2L);
        conversation.setTitle("Spring Boot");
        conversation.setCreatedAt(Instant.parse("2026-07-13T15:30:00Z"));
        conversation.setUpdatedAt(conversation.getCreatedAt());

        when(conversationService.listConversations()).thenReturn(List.of(conversation));

        mockMvc.perform(get("/api/conversations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Spring Boot"));
    }

    @Test
    void getConversation_returnsConversationWithMessages() throws Exception {
        Conversation conversation = new Conversation();
        conversation.setId(3L);
        conversation.setTitle("Java Basics");
        conversation.setCreatedAt(Instant.parse("2026-07-13T15:00:00Z"));
        conversation.setUpdatedAt(conversation.getCreatedAt());

        when(conversationService.getConversation(anyLong())).thenReturn(conversation);

        mockMvc.perform(get("/api/conversations/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.title").value("Java Basics"));
    }
}
