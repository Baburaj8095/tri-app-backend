package com.demoapp.server;

import com.demoapp.server.dto.AuthDtos;
import com.demoapp.server.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ApiIntegrationTests {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void homeReturns200() throws Exception {
        mockMvc.perform(get("/api/home"))
                .andExpect(status().isOk());
    }

    @Test
    void otpHappyPathWithDevEcho() throws Exception {
        AuthDtos.OtpRequest request = new AuthDtos.OtpRequest(AuthDtos.Purpose.LOGIN, AuthDtos.Channel.EMAIL, "admin@example.com", null);
        String response = mockMvc.perform(post("/api/auth/otp/request")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> responseMap = objectMapper.readValue(response, Map.class);
        String challengeId = (String) responseMap.get("challengeId");
        String devOtp = (String) responseMap.get("devOtp");

        AuthDtos.OtpVerifyRequest verifyRequest = new AuthDtos.OtpVerifyRequest(java.util.UUID.fromString(challengeId), devOtp);
        mockMvc.perform(post("/api/auth/otp/verify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(verifyRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void adminProductsAuthorization() throws Exception {
        AuthDtos.OtpRequest request = new AuthDtos.OtpRequest(AuthDtos.Purpose.LOGIN, AuthDtos.Channel.EMAIL, "admin@example.com", null);
        String response = mockMvc.perform(post("/api/auth/otp/request")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> responseMap = objectMapper.readValue(response, Map.class);
        String challengeId = (String) responseMap.get("challengeId");
        String devOtp = (String) responseMap.get("devOtp");
        AuthDtos.OtpVerifyRequest verifyRequest = new AuthDtos.OtpVerifyRequest(java.util.UUID.fromString(challengeId), devOtp);
        String verifyResponse = mockMvc.perform(post("/api/auth/otp/verify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(verifyRequest)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> verifyMap = objectMapper.readValue(verifyResponse, Map.class);
        String token = (String) verifyMap.get("token");

        mockMvc.perform(get("/api/admin/products"))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/api/admin/products")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
}