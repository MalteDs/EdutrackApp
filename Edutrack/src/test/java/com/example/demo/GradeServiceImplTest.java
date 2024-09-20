package com.example.demo;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.model.Grade;
import com.example.demo.repositories.GradeRepository;
import com.example.demo.services.impl.GradeServiceImpl;

public class GradeServiceImplTest {

    @Mock
    private GradeRepository gradeRepository;

    @InjectMocks
    private GradeServiceImpl gradeService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAssignFinalGrade() {
        // Crear un objeto Grade
        Grade grade = new Grade();
        grade.setName("John Doe"); // Usar setName() en lugar de setStudentName()
        grade.setFinalGrade(new BigDecimal(11));

        // No es necesario usar doNothing() ya que save() es un método void
        // Verifica que save() sea llamado correctamente
        gradeService.assignFinalGrade(grade);

        // Verificar que el método save fue llamado con el objeto grade
        verify(gradeRepository, times(1)).save(grade);
    }

    @Test
    public void testFindGradeByUserId() {
        when(gradeRepository.findGradeByUser_Id("John Doe")).thenReturn(new BigDecimal(9));
        BigDecimal grade = gradeService.findGradeByUserId("John Doe");
        assertEquals(new BigDecimal(9), grade);
    }

    @Test
    public void testFindGradeByStudent() {
        when(gradeRepository.findGradeByUser_Id("John Doe")).thenReturn(new BigDecimal(9));
        BigDecimal grade = gradeService.findGradeByStudent("John Doe");
        assertEquals(new BigDecimal(9), grade);
    }
}
