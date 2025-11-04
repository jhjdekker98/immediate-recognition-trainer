package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import java.util.List;
import nl.jhjdekker98.entity.User;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface UserRepository extends CrudRepository<User, Integer> {
    List<User> findByClassId(Integer classId);

    List<User> findByRole(User.Role role);
}
