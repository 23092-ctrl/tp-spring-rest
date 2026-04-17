package com.example.tpspringrest.repository;

import com.example.tpspringrest.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Recherche par nom (exact match)
    List<Student> findByName(String name);

    // Recherche par nom (contient, insensible à la casse) — pour /students/search?name=Ali
    List<Student> findByNameContainingIgnoreCase(String name);

    // Vérifier l'existence d'un email (pour éviter les doublons)
    boolean existsByEmail(String email);

    // Pagination avec filtrage par nom
    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
