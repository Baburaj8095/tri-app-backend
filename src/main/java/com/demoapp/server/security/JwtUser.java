package com.demoapp.server.security;

public record JwtUser(String userId, String role, String destination, String permissions) {
}