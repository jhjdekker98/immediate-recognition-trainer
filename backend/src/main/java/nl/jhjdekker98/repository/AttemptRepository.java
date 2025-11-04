package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import java.util.List;
import nl.jhjdekker98.entity.Attempt;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface AttemptRepository extends CrudRepository<Attempt, Integer> {
    List<Attempt> findByUserId(Integer userId);

    List<Attempt> findByPromptId(Integer promptId);

    List<Attempt> findByUserIdAndPromptId(Integer userId, Integer promptId);
}
