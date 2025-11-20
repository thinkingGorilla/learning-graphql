package me.thinking_gorilla.learninggraphql;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Genre {

    DANCE("댄스"),
    ROCK("락"),
    BALLADE("발라드"),
    JAZZ("재즈");

    private final String name;
}
