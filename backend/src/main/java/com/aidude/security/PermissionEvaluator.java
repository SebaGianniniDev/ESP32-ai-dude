package com.aidude.security;

public interface PermissionEvaluator {
    boolean isAllowed(String action);
}
