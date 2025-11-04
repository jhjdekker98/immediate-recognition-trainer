package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;
import nl.jhjdekker98.entity.OAuthAccount;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface OAuthAccountRepository extends CrudRepository<OAuthAccount, Integer> {
    List<OAuthAccount> findByUserId(Integer userId);

    Optional<OAuthAccount> findByProviderAndProviderUserId(String provider, String providerUserId);
}
