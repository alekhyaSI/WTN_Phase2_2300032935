package com.wtn.student.controller;
import com.wtn.student.service.StudentService; import com.wtn.student.entity.Student;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.http.MediaType; import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(StudentController.class)
class StudentControllerTest {
 @Autowired MockMvc mvc; @MockBean StudentService service;
 @Test void getStudent() throws Exception {Student s=new Student();s.setStudentId(1L);s.setStudentName("Asha");s.setDepartment("CSE");s.setEmail("a@b.com");s.setMarks(80);when(service.findById(1L)).thenReturn(s);
 mvc.perform(get("/students/1")).andExpect(status().isOk()).andExpect(jsonPath("$.studentName").value("Asha"));}
 @Test void createValidStudent() throws Exception {Student s=new Student();s.setStudentId(2L);s.setStudentName("Ravi");s.setDepartment("ECE");s.setEmail("r@b.com");s.setMarks(75);when(service.create(any())).thenReturn(s);
 mvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON).content("{\"studentName\":\"Ravi\",\"department\":\"ECE\",\"email\":\"r@b.com\",\"marks\":75}")).andExpect(status().isCreated());}
}
