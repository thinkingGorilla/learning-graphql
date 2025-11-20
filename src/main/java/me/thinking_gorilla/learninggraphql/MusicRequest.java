package me.thinking_gorilla.learninggraphql;

import lombok.Builder;

@Builder
public record MusicRequest(
        long id,
        String name,
        String releaseDate,
        Genre genre
) {

    public Music toEntity() {
        return Music.builder()
                .name(name)
                .releaseDate(releaseDate)
                .genre(genre)
                .build();
    }
}