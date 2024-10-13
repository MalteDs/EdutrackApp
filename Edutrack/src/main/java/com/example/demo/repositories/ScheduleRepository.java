package com.example.demo.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Schedule;
import java.util.List;
import java.util.Optional;


@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Integer>{

	/*@Query(value = "Select final_grade from grades where"
			+ "user_course_id = ?1 and subject_id = ?2 ",
			nativeQuery = true)
	BigDecimal findGradeByStudentSubject(Integer studentId, Integer subjectId);
	*/
	@Query(value = "Select * from schedule where"
			+ "user_course_id = ?1 ",
			nativeQuery = true)
	List<Schedule> findByTeacher(Integer teacherID);
	
	@Query(value = "Select * from schedule where"
			+ "course_id = ?1 ",
			nativeQuery = true)
	List<Schedule> findByCourse(Integer courseID);
	
	Optional<Schedule> findById(Integer id);
}
