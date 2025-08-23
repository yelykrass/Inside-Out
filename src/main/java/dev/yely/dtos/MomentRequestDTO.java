package dev.yely.dtos;

import dev.yely.models.Emotion;

public record MomentRequestDTO(
        String title,
        String date,
        String description,
        Emotion emotion) {
}
