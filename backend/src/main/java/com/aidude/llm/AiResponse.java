package com.aidude.llm;

import java.util.Objects;

public record AiResponse(String text) {
    public AiResponse {
        Objects.requireNonNull(text, "text");
    }

    @Override
    public String toString() {
        return "AiResponse[redacted]";
    }
}
