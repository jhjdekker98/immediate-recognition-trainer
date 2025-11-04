package nl.jhjdekker98.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import java.util.List;
import nl.jhjdekker98.entity.ClassSet;

@JdbcRepository(dialect = Dialect.MYSQL)
public interface ClassSetRepository extends CrudRepository<ClassSet, ClassSet.ClassSetId> {
    @SuppressWarnings("MicronautDataMethodInconsistency")
    List<ClassSet> findByClassId(Integer classId);
}
