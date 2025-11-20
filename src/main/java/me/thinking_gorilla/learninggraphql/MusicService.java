package me.thinking_gorilla.learninggraphql;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class MusicService {

    private final MusicRepository repository;

    public Music getMusicById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Music createMusic(Music music) {
        return repository.save(music);
    }
}
