package com.example.studentcrud;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository repository;
    public StudentController(StudentRepository repository) { this.repository = repository; }
    @GetMapping public List<Student> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Student one(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody Student student) {
        student.setId(null); return repository.save(student);
    }
    @PutMapping("/{id}") public Student update(@PathVariable Long id, @Valid @RequestBody Student input) {
        Student student = one(id);
        student.setName(input.getName()); student.setEmail(input.getEmail()); student.setCourse(input.getCourse());
        return repository.save(student);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repository.delete(one(id)); }
}
