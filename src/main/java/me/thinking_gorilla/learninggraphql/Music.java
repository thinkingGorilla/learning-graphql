package me.thinking_gorilla.learninggraphql;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Builder
@Entity
public class Music {

    @Id
    @GeneratedValue
    private Long id;
    // private String name;
    private ZonedDateTime releaseDate;
    private Genre genre;
}
