package me.thinking_gorilla.learninggraphql;

import graphql.GraphQLContext;
import graphql.execution.CoercedVariables;
import graphql.language.StringValue;
import graphql.language.Value;
import graphql.schema.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.util.Locale;

@Configuration
public class ScalarTypeConfig {

    @Bean
    public GraphQLScalarType zonedDateTimeScalar() {
        return GraphQLScalarType.newScalar()
                .name("ZonedDateTime")
                .description("ZonedDateTime Scalar")
                .coercing(
                        new Coercing<ZonedDateTime, String>() {

                            // @formatter:off
                            @Override
                            public ZonedDateTime parseValue(Object input, GraphQLContext graphQLContext, Locale locale)
                            throws CoercingParseValueException
                            {
                                try {
                                    if (input instanceof String) return ZonedDateTime.parse((String) input);
                                    throw new CoercingParseValueException("Expected a String");
                                } catch (DateTimeException e) {
                                    throw new CoercingParseValueException("Expected ISO 8601 time format");
                                }
                            }

                            @Override
                            public ZonedDateTime
                            parseLiteral(Value<?> input, CoercedVariables variables, GraphQLContext graphQLContext, Locale locale)
                            throws CoercingParseLiteralException
                            {
                                if (input instanceof StringValue) {
                                    try {
                                        return ZonedDateTime.parse(((StringValue) input).getValue());
                                    } catch (DateTimeException e) {
                                        throw new CoercingParseValueException("Expected ISO 8601 time format");
                                    }
                                }
                                throw new CoercingParseValueException("Expected a String");
                            }

                            @Override
                            public String serialize(Object dataFetcherResult, GraphQLContext graphQLContext, Locale locale)
                            throws CoercingSerializeException
                            {
                                if (dataFetcherResult instanceof ZonedDateTime) {
                                    return ((ZonedDateTime) dataFetcherResult).toOffsetDateTime().toString();
                                }
                                throw new CoercingSerializeException("Expected a ZonedDateTime object.");
                            }
                            // @formatter:on
                        }
                )
                .build();
    }
}
