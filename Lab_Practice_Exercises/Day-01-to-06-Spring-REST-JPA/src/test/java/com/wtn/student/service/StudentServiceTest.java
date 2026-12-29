package com.wtn.student.service;
import com.wtn.student.entity.Student; import com.wtn.student.repository.StudentRepository; import com.wtn.student.exception.StudentNotFoundException;
import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import java.util.*;
import static org.mockito.Mockito.*; import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
 @Mock StudentRepository repo; @InjectMocks StudentService service;
 Student sample(){Student s=new Student();s.setStudentName("Asha");s.setDepartment("CSE");s.setEmail("asha@example.com");s.setMarks(90);return s;}
 @Test void createsStudent(){Student s=sample();when(repo.save(s)).thenReturn(s);assertEquals("Asha",service.create(s).getStudentName());verify(repo).save(s);}
 @Test void retrievesStudent(){Student s=sample();when(repo.findById(1L)).thenReturn(Optional.of(s));assertEquals(90,service.findById(1L).getMarks());}
 @Test void missingStudentThrows(){when(repo.findById(99L)).thenReturn(Optional.empty());assertThrows(StudentNotFoundException.class,()->service.findById(99L));}
 @Test void deletesStudent(){when(repo.existsById(1L)).thenReturn(true);service.delete(1L);verify(repo).deleteById(1L);}
}
