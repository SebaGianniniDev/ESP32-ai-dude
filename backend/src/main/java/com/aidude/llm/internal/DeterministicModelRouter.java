package com.aidude.llm.internal;

import com.aidude.llm.AiProvider;
import com.aidude.llm.ModelRouter;
import java.util.Collection;
import java.util.Optional;
import java.util.TreeMap;

public final class DeterministicModelRouter implements ModelRouter {
    private final Optional<AiProvider> selected;

    public DeterministicModelRouter(Collection<? extends AiProvider> providers) {
        var byId = new TreeMap<String, AiProvider>();
        for (var provider : providers) {
            var id = provider.id();
            if (id == null || id.isBlank() || byId.putIfAbsent(id, provider) != null) {
                throw new IllegalArgumentException("Expected unique, non-blank provider IDs");
            }
        }
        selected = byId.values().stream()
                .filter(provider -> provider.capabilities().supportsText())
                .findFirst();
    }

    @Override
    public Optional<AiProvider> selectForText() {
        return selected;
    }
}
