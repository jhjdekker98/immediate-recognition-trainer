package nl.jhjdekker98.service;

import jakarta.inject.Singleton;
import java.util.List;
import nl.jhjdekker98.entity.Attempt;
import nl.jhjdekker98.entity.Class;
import nl.jhjdekker98.entity.User;
import nl.jhjdekker98.repository.AttemptRepository;
import nl.jhjdekker98.repository.ClassRepository;
import nl.jhjdekker98.repository.ClassSetRepository;
import nl.jhjdekker98.repository.PromptSetRepository;
import nl.jhjdekker98.repository.UserRepository;

@Singleton
public class ClassService {
    private final ClassRepository classRepository;
    private final UserRepository userRepository;
    private final AttemptRepository attemptRepository;
    private final ClassSetRepository classSetRepository;
    private final PromptSetRepository promptSetRepository;

    public ClassService(ClassRepository classRepository,
                        UserRepository userRepository,
                        AttemptRepository attemptRepository,
                        ClassSetRepository classSetRepository,
                        PromptSetRepository promptSetRepository) {
        this.classRepository = classRepository;
        this.userRepository = userRepository;
        this.attemptRepository = attemptRepository;
        this.classSetRepository = classSetRepository;
        this.promptSetRepository = promptSetRepository;
    }

    public List<Class> getAllClasses() {
        return classRepository.findAll();
    }

    public List<User> getClassUsers(Integer classId) {
        return userRepository.findByClassId(classId);
    }

    public List<Attempt> getAllAttemptsForClass(Integer classId) {
        final List<User> users = getClassUsers(classId);
        return users.stream()
                .flatMap(u -> attemptRepository.findByUserId(u.id()).stream())
                .toList();
    }
}
