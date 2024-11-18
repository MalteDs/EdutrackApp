package com.example.demo.controllers;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Grade;
import com.example.demo.model.Subject;
import com.example.demo.services.interfaces.GradeService;
import com.example.demo.services.interfaces.UserService;
import com.example.demo.services.interfaces.SubjectService;
import com.example.demo.DTO.GradeDTO;
import com.example.demo.model.User;

@RestController
@RequestMapping("/api/grade")
public class GradesController{
	
	@Autowired
	GradeService gradeService;
	@Autowired
    UserService userService;
	@Autowired
	SubjectService subjectService;
    
	
	@GetMapping("student/subject")
	@PreAuthorize("hasRole('GRADE_ASSIGMENT') or #idS == authentication.principal.id")
	public BigDecimal gradeStudenOneSubject(@RequestParam("idS") Integer idS, @RequestParam("idSubject") Integer idSubject) { 
		return gradeService.findGradeStudentSubject(idS, idSubject);
	}
	 
	@GetMapping("student/{id}")
	@PreAuthorize("hasRole('GRADE_ASSIGNMENT') or #id == authentication.principal.id")
	public List<GradeDTO> allGradesStuden(@PathVariable("id") Integer id) {
		List<Grade> studentGrades=gradeService.findAllGradeStudent(id);
		return studentGrades.stream()
	                .map(grade -> {
	                    GradeDTO dto = new GradeDTO();
	                    dto.setStudent(grade.getUser().getName());
	                    dto.setObservations(grade.getObservations());
	                    dto.setGrade(grade.getFinalGrade());
	                    dto.setSubject(grade.getSubjectGrade().getName());
	                    dto.setPass(grade.getFinalGrade().compareTo(grade.getSubjectGrade().getMinimumPassingGrade())>=0  );
	                    return dto;
	                })
	                .collect(Collectors.toList());
		 
	}

	@PutMapping("grade/student/{studentId}/subject/{subjectId}")
	@PreAuthorize("hasRole('GRADE_ASSIGNMENT')")
	public ResponseEntity<String> updateGradeStudentSubject(
			@PathVariable Integer studentId,
			@PathVariable Integer subjectId,
			@RequestBody GradeDTO gradeDTO) {
		try {
			BigDecimal newGrade = gradeDTO.getGrade();
			
			// Validar que gradeDTO contenga una nueva nota
			if (newGrade == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
									.body("La nueva calificación es requerida");
			}
			
			// Actualizar la nota usando el servicio
			gradeService.updateGradeStudentSubject(studentId, subjectId, newGrade);
			
			return ResponseEntity.ok("Nota actualizada exitosamente");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
								.body("Error al actualizar la nota: " + e.getMessage());
		}
	}

	@PostMapping("grade")
	@PreAuthorize("hasRole('GRADE_ASSIGNMENT')")
    public ResponseEntity<String> createGrade(@RequestBody GradeDTO gradeDTO) {
        // Buscamos al estudiante y la materia por sus nombres
        User student = userService.findByUsername(gradeDTO.getStudent());
        Subject subject = subjectService.findByName(gradeDTO.getSubject());

        if (student == null || subject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Estudiante o materia no encontrados");
        }

        Grade newGrade = new Grade();
        newGrade.setUser(student);
        newGrade.setSubjectGrade(subject);
        newGrade.setFinalGrade(gradeDTO.getGrade());
        newGrade.setObservations(gradeDTO.getObservations());

        gradeService.assigGrade(newGrade);

        return ResponseEntity.status(HttpStatus.CREATED).body("Calificación creada exitosamente");
    }
}
	 
	
	 
	 
