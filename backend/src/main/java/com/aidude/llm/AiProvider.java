package com.aidude.llm;

public interface AiProvider {
    String id();
    ModelCapabilities capabilities();
    AiResponse generate(AiRequest request);
}
