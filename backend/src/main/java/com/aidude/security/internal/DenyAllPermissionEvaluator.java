package com.aidude.security.internal;

import com.aidude.security.PermissionEvaluator;

public final class DenyAllPermissionEvaluator implements PermissionEvaluator {
    @Override
    public boolean isAllowed(String action) {
        return false;
    }
}
