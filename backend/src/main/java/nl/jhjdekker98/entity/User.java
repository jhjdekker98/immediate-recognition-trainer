package nl.jhjdekker98.entity;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.model.naming.NamingStrategies;

@MappedEntity(value = "users", namingStrategy = NamingStrategies.Raw.class)
public record User(
        @Id @GeneratedValue(GeneratedValue.Type.IDENTITY)
        Integer id,
        @NonNull
        String name,
        @NonNull
        Role role,
        Integer classId
) {
    public enum Role {STUDENT, TEACHER, ADMIN}
}
