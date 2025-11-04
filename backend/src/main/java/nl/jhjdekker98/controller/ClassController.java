package nl.jhjdekker98.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import java.util.List;
import nl.jhjdekker98.entity.Attempt;
import nl.jhjdekker98.entity.Class;
import nl.jhjdekker98.entity.User;
import nl.jhjdekker98.service.ClassService;

@Controller("/class")
public class ClassController {
    private final ClassService classService;

    public ClassController(ClassService classService) {
        this.classService = classService;
    }

    @Get("/")
    public List<String> getAllClasses() {
        return classService.getAllClasses().stream().map(Class::toString).toList();
    }

    @Get("/{classId}")
    public List<String> getClassUsers(@PathVariable int classId) {
        return classService.getClassUsers(classId).stream().map(User::toString).toList();
    }

    @Get("/{classId}/attempts")
    public List<String> getAllAttempts(@PathVariable int classId) {
        return classService.getAllAttemptsForClass(classId).stream().map(Attempt::toString).toList();
    }
}
