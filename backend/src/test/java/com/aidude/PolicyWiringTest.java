package com.aidude;

import com.aidude.llm.ModelRouter;
import com.aidude.security.PermissionEvaluator;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PolicyWiringTest {
    @Test
    void wiresPoliciesWithoutRealProviders() {
        try (var context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().setActiveProfiles("test");
            context.scan("com.aidude.llm.internal", "com.aidude.security.internal");
            context.refresh();
            assertTrue(context.getBean(ModelRouter.class).selectForText().isEmpty());
            assertFalse(context.getBean(PermissionEvaluator.class).isAllowed("write"));
        }
    }
}
