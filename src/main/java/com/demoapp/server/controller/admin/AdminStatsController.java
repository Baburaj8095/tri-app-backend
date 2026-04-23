package com.demoapp.server.controller.admin;

import com.demoapp.server.repository.UserRepository;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/stats")
public class AdminStatsController {
    private final UserRepository userRepository;

    public AdminStatsController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public Map<String, Long> userStats() {
        return Map.of(
                "total", userRepository.count(),
                "admins", userRepository.countByRole("ADMIN"),
                "superAdmins", userRepository.countByRole("SUPER_ADMIN"),
                "users", userRepository.countByRole("USER")
        );
    }
}