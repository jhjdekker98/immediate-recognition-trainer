package nl.jhjdekker98.entity;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.model.naming.NamingStrategies;
import java.time.Instant;

@MappedEntity(value = "oauth_accounts", namingStrategy = NamingStrategies.Raw.class)
public record OAuthAccount(
        @Id @GeneratedValue(GeneratedValue.Type.IDENTITY)
        Integer id,
        @NonNull
        Integer userId,
        @NonNull
        String provider,
        @NonNull
        String providerUserId,
        String accessToken,
        String refreshToken,
        Instant tokenExpiry
) {
}
