package dev.yely.dtos;

import java.time.LocalDate;

import dev.yely.models.Emotion;

public record MomentResponseDTO(
        String id,
        String title,
        LocalDate date,
        String description,
        Emotion emotion,
        boolean isPositive) {
}
