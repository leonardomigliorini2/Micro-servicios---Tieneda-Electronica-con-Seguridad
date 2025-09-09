package com.MicroserviciosSecurity.security.Dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"username","name", "jwt","status"})
public record AuthResponseDto(String username,
                              String message,
                              String jwt,
                              boolean Status) {

}
