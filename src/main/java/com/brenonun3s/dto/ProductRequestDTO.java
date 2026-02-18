package com.brenonun3s.dto;

public record ProductRequestDTO(
        String name,
        Long amount,
        Long quantity,
        String currency) {

}
