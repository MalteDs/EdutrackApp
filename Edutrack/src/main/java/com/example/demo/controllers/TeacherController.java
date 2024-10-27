package com.example.demo.controllers;

import com.example.demo.model.User;
import com.example.demo.model.Course;
import com.example.demo.services.interfaces.UserService;
import com.example.demo.services.interfaces.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    // Asigna un docente a una materia usando RequestParam
    @PostMapping("/assign")
    public ResponseEntity<String> assignTeacherToCourse(
            @RequestParam String teacherName, 
            @RequestParam String courseName) {
        
        User teacher = userService.findByUsername(teacherName);
        Course course = courseService.findByName(courseName);

        if (teacher == null || course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Docente o materia no encontrada");
        }

        teacher.setCourse(course); // Asigna el curso al docente
        courseService.saveCourse(course); // Guarda los cambios en el curso

        return ResponseEntity.ok("Docente asignado a la materia exitosamente");
    }

    // Obtiene las materias asignadas a un docente específico
    @GetMapping("/{teacherUsername}/courses")
    public ResponseEntity<List<Course>> getCoursesForTeacher(@PathVariable String teacherUsername) {
        User teacher = userService.findByUsername(teacherUsername);

        if (teacher == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.ok(List.of(teacher.getCourse()));
    }
}
