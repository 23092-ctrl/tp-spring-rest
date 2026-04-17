package com.example.tpspringrest.repository;

import com.example.tpspringrest.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Récupérer toutes les inscriptions d'un étudiant
    List<Enrollment> findByStudentId(Long studentId);

    // Récupérer toutes les inscriptions d'un cours
    List<Enrollment> findByCourseId(Long courseId);

    // Vérifier si un étudiant est déjà inscrit à un cours
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    // Trouver une inscription spécifique
    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);
}
