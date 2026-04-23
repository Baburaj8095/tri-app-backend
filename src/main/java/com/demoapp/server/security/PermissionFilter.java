package com.demoapp.server.security;

import java.util.Arrays;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component("permissionFilter")
public class PermissionFilter {
    public boolean hasAny(String... permissions) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getAuthorities() == null) {
            return false;
        }
        List<String> perms = Arrays.stream(permissions)
                .map(String::toUpperCase)
                .map(p -> "PERM_" + p)
                .toList();
        return auth.getAuthorities().stream()
                .anyMatch(authority -> perms.contains(authority.getAuthority()));
    }
}