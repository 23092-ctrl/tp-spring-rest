package com.example.tpspringrest.controller;

import com.example.tpspringrest.dto.EnrollmentResponseDTO;
import com.example.tpspringrest.entity.Course;
import com.example.tpspringrest.entity.Enrollment;
import com.example.tpspringrest.entity.Student;
import com.example.tpspringrest.exception.ResourceNotFoundException;
import com.example.tpspringrest.repository.CourseRepository;
import com.example.tpspringrest.repository.EnrollmentRepository;
import com.example.tpspringrest.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller gérant les inscriptions (Bonus — relation ManyToMany via Enrollment).
 *
 * Endpoints :
 *   POST   /enrollments/{studentId}/courses/{courseId}  → inscrire un étudiant
 *   DELETE /enrollments/{studentId}/courses/{courseId}  → désinscrire
 *   GET    /enrollments/student/{studentId}             → cours d'un étudiant
 *   GET    /enrollments/course/{courseId}               → étudiants d'un cours
 */
@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository    studentRepository;
    private final CourseRepository     courseRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository,
                                 StudentRepository studentRepository,
                                 CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository    = studentRepository;
        this.courseRepository     = courseRepository;
    }

    // ----------------------------------------------------------------
    // POST /enrollments/{studentId}/courses/{courseId}
    // ----------------------------------------------------------------
    @PostMapping("/{studentId}/courses/{courseId}")
    @Transactional
    public ResponseEntity<EnrollmentResponseDTO> enroll(@PathVariable Long studentId,
                                                         @PathVariable Long courseId) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new IllegalStateException(
                    "L'étudiant " + studentId + " est déjà inscrit au cours " + courseId);
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        Enrollment enrollment = enrollmentRepository.save(new Enrollment(student, course));
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(enrollment));
    }

    // ----------------------------------------------------------------
    // DELETE /enrollments/{studentId}/courses/{courseId}
    // ----------------------------------------------------------------
    @DeleteMapping("/{studentId}/courses/{courseId}")
    @Transactional
    public ResponseEntity<Void> unenroll(@PathVariable Long studentId,
                                          @PathVariable Long courseId) {
        Enrollment enrollment = enrollmentRepository
                .findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inscription introuvable pour étudiant " + studentId + " et cours " + courseId));
        enrollmentRepository.delete(enrollment);
        return ResponseEntity.noContent().build();
    }

    // ----------------------------------------------------------------
    // GET /enrollments/student/{studentId}   → cours d'un étudiant
    // ----------------------------------------------------------------
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getByStudent(@PathVariable Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student", studentId);
        }
        List<EnrollmentResponseDTO> dtos = enrollmentRepository
                .findByStudentId(studentId)
                .stream()
                .map(this::toDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    // ----------------------------------------------------------------
    // GET /enrollments/course/{courseId}    → étudiants d'un cours
    // ----------------------------------------------------------------
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getByCourse(@PathVariable Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException("Course", courseId);
        }
        List<EnrollmentResponseDTO> dtos = enrollmentRepository
                .findByCourseId(courseId)
                .stream()
                .map(this::toDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    // ----------------------------------------------------------------
    // Helper : Enrollment → DTO
    // ----------------------------------------------------------------
    private EnrollmentResponseDTO toDTO(Enrollment e) {
        return new EnrollmentResponseDTO(
                e.getId(),
                e.getStudent().getId(),
                e.getStudent().getName(),
                e.getCourse().getId(),
                e.getCourse().getTitle(),
                e.getEnrolledAt()
        );
    }
}
