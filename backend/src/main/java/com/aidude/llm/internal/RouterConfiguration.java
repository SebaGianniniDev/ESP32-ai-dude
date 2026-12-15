package com.aidude.llm.internal;

import com.aidude.llm.AiProvider;
import com.aidude.llm.ModelRouter;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class RouterConfiguration {
    @Bean
    ModelRouter modelRouter(List<AiProvider> providers) {
        return new DeterministicModelRouter(providers);
    }
}
