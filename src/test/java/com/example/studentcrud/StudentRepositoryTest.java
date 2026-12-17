package com.example.studentcrud;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
class StudentRepositoryTest {
    @Autowired StudentRepository repository;
    @Test void crudOperations() {
        Student saved = repository.saveAndFlush(new Student("Demo Student", "demo@example.com", "EXTC"));
        Long id = saved.getId();
        assertThat(id).isNotNull();
        assertThat(repository.findById(id)).isPresent();
        assertThat(repository.findAll()).extracting(Student::getId).contains(id);
        saved.setCourse("Java"); repository.saveAndFlush(saved);
        assertThat(repository.findById(id).orElseThrow().getCourse()).isEqualTo("Java");
        repository.deleteById(id); repository.flush();
        assertThat(repository.findById(id)).isEmpty();
    }
}
