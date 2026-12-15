package com.aidude.llm;

public record AiRequest(String prompt) {
    public AiRequest {
        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException("Prompt must not be blank");
        }
    }

    @Override
    public String toString() {
        return "AiRequest[redacted]";
    }
}
