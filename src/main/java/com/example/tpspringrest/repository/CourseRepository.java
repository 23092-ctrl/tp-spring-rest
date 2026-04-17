package com.example.tpspringrest.repository;

import com.example.tpspringrest.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Recherche par titre (contient, insensible à la casse)
    List<Course> findByTitleContainingIgnoreCase(String title);

    // Vérifier l'existence d'un titre
    boolean existsByTitle(String title);
}
