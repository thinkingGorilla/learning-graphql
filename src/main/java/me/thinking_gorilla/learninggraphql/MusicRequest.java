package me.thinking_gorilla.learninggraphql;

import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record MusicRequest(
        long id,
        String name,
        ZonedDateTime releaseDate,
        Genre genre
) {

    public Music toEntity() {
        return Music.builder()
                // .name(name)
                .releaseDate(releaseDate)
                .genre(genre)
                .build();
    }
}