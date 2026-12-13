package com.example.services;

import com.example.entity.Department;
import com.example.entity.Student;
import com.example.repositery.DepartmentRepository;
import com.example.repositery.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServicesTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private StudentServices studentServices;

    @Test
    void createsStudentInExistingDepartment() {
        Department department = new Department();
        when(departmentRepository.getDepartmentById(12L)).thenReturn(department);
        Student student = new Student();

        studentServices.createStudent(student, 12L);

        assertThat(student.getDepartment()).isSameAs(department);
        verify(studentRepository).save(student);
    }

    @Test
    void rejectsUnknownDepartmentWithoutSavingStudent() {
        when(departmentRepository.getDepartmentById(12L)).thenReturn(null);

        assertThatThrownBy(() -> studentServices.createStudent(new Student(), 12L))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(exception -> assertThat(((ResponseStatusException) exception).getStatusCode())
                        .isEqualTo(HttpStatus.NOT_FOUND));

        verifyNoInteractions(studentRepository);
    }

    @Test
    void createsDepartmentAndStudentTogether() {
        Student student = new Student();

        studentServices.createStudent(student, Long.parseLong("Engineering"));

        ArgumentCaptor<Department> departmentCaptor = ArgumentCaptor.forClass(Department.class);
        verify(departmentRepository).save(departmentCaptor.capture());
        assertThat(departmentCaptor.getValue().getName()).isEqualTo("Engineering");
        assertThat(student.getDepartment()).isSameAs(departmentCaptor.getValue());
        verify(studentRepository).save(student);
    }

    @Test
    void rejectsBlankDepartmentNameWithoutSaving() {
        assertThatThrownBy(() -> studentServices.createStudent(new Student(), Long.parseLong("  ")))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(exception -> assertThat(((ResponseStatusException) exception).getStatusCode())
                        .isEqualTo(HttpStatus.BAD_REQUEST));

        verifyNoInteractions(departmentRepository, studentRepository);
    }
}
