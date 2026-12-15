package com.aidude.security;

import com.aidude.security.internal.DenyAllPermissionEvaluator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class PermissionTest {
    @Test
    void deniesEveryActionIncludingMalformedOnes() {
        PermissionEvaluator policy = new DenyAllPermissionEvaluator();
        for (String action : new String[]{null, "", "read", "write", "unknown"}) {
            assertFalse(policy.isAllowed(action));
        }
    }
}
