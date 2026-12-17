package com.example.studentcrud;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentValidationTest {
    @Autowired MockMvc mvc;
    @MockitoBean StudentRepository repository;
    @Test void rejectsInvalidCreate() throws Exception {
        mvc.perform(post("/api/students").contentType("application/json")
            .content("{\"name\":\"\",\"email\":\"bad\",\"course\":\"\"}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name").exists())
            .andExpect(jsonPath("$.errors.email").exists()).andExpect(jsonPath("$.errors.course").exists());
        verifyNoInteractions(repository);
    }
    @Test void rejectsInvalidUpdate() throws Exception {
        mvc.perform(put("/api/students/1").contentType("application/json").content("{}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name").exists());
        verifyNoInteractions(repository);
    }
    @Test void missingStudent() throws Exception {
        when(repository.findById(999L)).thenReturn(Optional.empty());
        mvc.perform(get("/api/students/999")).andExpect(status().isNotFound());
    }
    @Test void malformedJson() throws Exception {
        mvc.perform(post("/api/students").contentType("application/json").content("{"))
            .andExpect(status().isBadRequest());
    }
    @Test void invalidId() throws Exception {
        mvc.perform(get("/api/students/abc")).andExpect(status().isBadRequest());
    }
}
