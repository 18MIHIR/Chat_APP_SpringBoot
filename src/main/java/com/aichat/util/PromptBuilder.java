package com.aichat.util;

import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {

    private static final String SYSTEM_PROMPT = """
            You are a helpful Java tutor.
            Explain concepts clearly and concisely.
            Use examples when helpful.

            Question:
            %s
            """;

    public String build(String userMessage) {
        return SYSTEM_PROMPT.formatted(userMessage.trim());
    }
}
