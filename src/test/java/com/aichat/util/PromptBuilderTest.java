package com.aichat.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PromptBuilderTest {

    private final PromptBuilder promptBuilder = new PromptBuilder();

    @Test
    void build_includesUserMessage() {
        String result = promptBuilder.build("Explain HashMap");
        assertTrue(result.contains("Explain HashMap"));
        assertTrue(result.contains("Java tutor"));
    }

    @Test
    void build_trimsWhitespace() {
        String result = promptBuilder.build("  What is Spring Boot?  ");
        assertTrue(result.contains("What is Spring Boot?"));
    }
}
