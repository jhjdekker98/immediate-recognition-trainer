package nl.jhjdekker98.entity;

import io.micronaut.data.annotation.Embeddable;
import io.micronaut.data.annotation.EmbeddedId;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.model.naming.NamingStrategies;
import java.util.Objects;

@MappedEntity(value = "class_sets", namingStrategy = NamingStrategies.Raw.class)
public record ClassSet(
        @EmbeddedId
        ClassSetId classSetId
) {
    @Embeddable
    public static class ClassSetId {
        private final int classId;
        private final int setId;

        public ClassSetId(int classId, int setId) {
            this.classId = classId;
            this.setId = setId;
        }

        public int getClassId() {
            return this.classId;
        }

        public int getSetId() {
            return this.setId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            final ClassSetId compare = (ClassSetId) o;
            return classId == compare.classId &&
                    setId == compare.setId;
        }

        @Override
        public int hashCode() {
            return Objects.hash(classId, setId);
        }
    }
}