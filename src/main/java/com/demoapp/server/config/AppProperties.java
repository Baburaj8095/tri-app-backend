package com.demoapp.server.config;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private Jwt jwt = new Jwt();
    private Otp otp = new Otp();
    private Cors cors = new Cors();
    private Flyway flyway = new Flyway();

    public Jwt getJwt() {
        return jwt;
    }

    public void setJwt(Jwt jwt) {
        this.jwt = jwt;
    }

    public Otp getOtp() {
        return otp;
    }

    public void setOtp(Otp otp) {
        this.otp = otp;
    }

    public Cors getCors() {
        return cors;
    }

    public void setCors(Cors cors) {
        this.cors = cors;
    }

    public Flyway getFlyway() {
        return flyway;
    }

    public void setFlyway(Flyway flyway) {
        this.flyway = flyway;
    }

    public static class Jwt {
        private String secret;
        private String issuer;
        private int ttlMinutes;

        public String getSecret() {
            return secret;
        }

        public void setSecret(String secret) {
            this.secret = secret;
        }

        public String getIssuer() {
            return issuer;
        }

        public void setIssuer(String issuer) {
            this.issuer = issuer;
        }

        public int getTtlMinutes() {
            return ttlMinutes;
        }

        public void setTtlMinutes(int ttlMinutes) {
            this.ttlMinutes = ttlMinutes;
        }
    }

    public static class Otp {
        private int expiryMinutes;
        private int throttleSeconds;
        private boolean devEcho;

        public int getExpiryMinutes() {
            return expiryMinutes;
        }

        public void setExpiryMinutes(int expiryMinutes) {
            this.expiryMinutes = expiryMinutes;
        }

        public int getThrottleSeconds() {
            return throttleSeconds;
        }

        public void setThrottleSeconds(int throttleSeconds) {
            this.throttleSeconds = throttleSeconds;
        }

        public boolean isDevEcho() {
            return devEcho;
        }

        public void setDevEcho(boolean devEcho) {
            this.devEcho = devEcho;
        }
    }

    public static class Cors {
        private List<String> allowedOrigins;

        public List<String> getAllowedOrigins() {
            return allowedOrigins;
        }

        public void setAllowedOrigins(List<String> allowedOrigins) {
            this.allowedOrigins = allowedOrigins;
        }
    }

    public static class Flyway {
        private boolean resetOnStartup;

        public boolean isResetOnStartup() {
            return resetOnStartup;
        }

        public void setResetOnStartup(boolean resetOnStartup) {
            this.resetOnStartup = resetOnStartup;
        }
    }
}