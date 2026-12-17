package com.aidude.llm;

import com.aidude.llm.internal.DeterministicModelRouter;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RouterTest {
    private final AiProvider alpha = new FakeProvider("alpha", new ModelCapabilities(true));
    private final AiProvider beta = new FakeProvider("beta", new ModelCapabilities(true));
    private final AiProvider incompatible = new FakeProvider("a", new ModelCapabilities(false));

    @Test
    void selectsCompatibleProviderIndependentlyOfRegistrationOrder() {
        for (var providers : List.of(List.of(beta, incompatible, alpha), List.of(alpha, beta))) {
            ModelRouter router = new DeterministicModelRouter(providers);
            var selected = router.selectForText().orElseThrow();
            assertSame(alpha, selected);
            assertEquals(new AiResponse("alpha:sample"), selected.generate(new AiRequest("sample")));
        }
    }

    @Test
    void noFallbackWhenNoProviderCanHandleText() {
        assertTrue(new DeterministicModelRouter(List.of()).selectForText().isEmpty());
        assertTrue(new DeterministicModelRouter(List.of(incompatible)).selectForText().isEmpty());
    }

    @Test
    void rejectsAmbiguousAndBlankIds() {
        assertThrows(IllegalArgumentException.class,
                () -> new DeterministicModelRouter(List.of(alpha, alpha)));
        assertThrows(IllegalArgumentException.class,
                () -> new DeterministicModelRouter(List.of(new FakeProvider(" ", alpha.capabilities()))));
    }

    @Test
    void validatesInputAndRedactsPayloads() {
        assertThrows(IllegalArgumentException.class, () -> new AiRequest(" "));
        assertThrows(IllegalArgumentException.class, () -> new AiRequest(null));
        assertThrows(NullPointerException.class, () -> new AiResponse(null));
        assertFalse(new AiRequest("sample").toString().contains("sample"));
        assertFalse(new AiResponse("sample").toString().contains("sample"));
    }
}
