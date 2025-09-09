package com.MicroserviciosSecurity.security.Dto;

import jakarta.validation.constraints.NotBlank;

public record AuthLoginRequestDto(@NotBlank String username, @NotBlank String password) {
}
