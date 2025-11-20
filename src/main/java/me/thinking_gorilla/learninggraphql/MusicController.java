package me.thinking_gorilla.learninggraphql;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@RequiredArgsConstructor
@Controller
public class MusicController {

    private final MusicService musicService;

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "{\"hello\": \"world\"}";
    }

    @QueryMapping
    public Music music(@Argument Long id) {
        log.info("music query: {}", id);
        return musicService.getMusicById(id);

    }

    @MutationMapping
    public Music createMusic(@Argument MusicRequest request) {
        log.info("createMusic mutation: {}", request);
        return musicService.createMusic(request.toEntity());
    }
}
