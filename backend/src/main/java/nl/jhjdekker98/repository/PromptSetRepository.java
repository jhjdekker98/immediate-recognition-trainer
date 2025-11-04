package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import nl.jhjdekker98.entity.PromptSet;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface PromptSetRepository extends CrudRepository<PromptSet, Integer> {
}
