package nl.jhjdekker98.entity;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.model.naming.NamingStrategies;

@MappedEntity(value = "prompts", namingStrategy = NamingStrategies.Raw.class)
public record Prompt(
        @Id @GeneratedValue(GeneratedValue.Type.IDENTITY)
        Integer id,
        @NonNull
        Integer setId,
        @NonNull
        String source,
        @NonNull
        String target
) {
}
