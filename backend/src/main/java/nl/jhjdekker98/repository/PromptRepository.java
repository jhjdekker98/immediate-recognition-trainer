package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import java.util.List;
import nl.jhjdekker98.entity.Prompt;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface PromptRepository extends CrudRepository<Prompt, Integer> {
    List<Prompt> findBySetId(Integer setId);
}
