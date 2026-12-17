package com.aidude.llm;

record FakeProvider(String id, ModelCapabilities capabilities) implements AiProvider {
    @Override
    public AiResponse generate(AiRequest request) {
        return new AiResponse(id + ":" + request.prompt());
    }
}
