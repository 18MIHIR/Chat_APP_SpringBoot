package com.aichat.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {

    @NotBlank(message = "Message must not be blank")
    private String message;

    private Long conversationId;

    public ChatRequest() {
    }

    public ChatRequest(String message) {
        this.message = message;
    }
}
