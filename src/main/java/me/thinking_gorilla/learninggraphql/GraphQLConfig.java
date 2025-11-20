package me.thinking_gorilla.learninggraphql;

import graphql.schema.GraphQLScalarType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@RequiredArgsConstructor
@Configuration
public class GraphQLConfig {

    private final GraphQLScalarType zonedDateTimeScalar;

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        return builder -> builder.scalar(zonedDateTimeScalar);
    }
}
