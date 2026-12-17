package com.aidude.llm;

import java.util.Optional;

public interface ModelRouter {
    Optional<AiProvider> selectForText();
}
