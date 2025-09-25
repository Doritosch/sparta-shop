package com.sparta.myselectshop.dto;

public record ProductRequestDto(
        String title,
        String image,
        String link,
        int lprice
) {
}
