package com.resolveai.common.controller;

import com.resolveai.common.exception.ResourceNotFoundException;
import com.resolveai.common.response.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Profile("dev")
@RestController
@RequestMapping("/api/v1/test")
public class TestController {

    @GetMapping("/health")
    public ApiResponse<Map<String, String>> health() {
        return ApiResponse.success(
                "ResolveAI backend is running",
                Map.of(
                        "application", "ResolveAI",
                        "status", "UP",
                        "version", "1.0.0"
                )
        );
    }

    @GetMapping("/error")
    public ApiResponse<Void> testError() {
        throw new ResourceNotFoundException("Test resource not found");
    }

    @GetMapping("/validate")
    public ApiResponse<String> validate(@Valid @ModelAttribute TestRequest request) {
        return ApiResponse.success("Validation successful", request.email());
    }

    public record TestRequest(
            @NotBlank(message = "Email is required")
            @Email(message = "Invalid email format")
            String email
    ) {
    }
}
