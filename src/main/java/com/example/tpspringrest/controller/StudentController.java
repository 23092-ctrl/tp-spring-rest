package com.example.tpspringrest.controller;

import com.example.tpspringrest.dto.StudentDTO;
import com.example.tpspringrest.entity.Student;
import com.example.tpspringrest.exception.ResourceNotFoundException;
import com.example.tpspringrest.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller pour la gestion des étudiants.
 *
 * @RestController = @Controller + @ResponseBody
 *   → toutes les méthodes retournent du JSON directement (pas une vue Thymeleaf).
 * @Controller       → retourne le NOM d'une vue (Thymeleaf, JSP…)
 * @RestController   → retourne les DONNÉES sérialisées en JSON/XML
 */
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ----------------------------------------------------------------
    // GET /students          — liste complète
    // GET /students?page=0&size=5&sort=name  — liste paginée
    // ----------------------------------------------------------------
    @GetMapping
    public ResponseEntity<Page<Student>> getAll(
            @RequestParam(defaultValue = "0")    int    page,
            @RequestParam(defaultValue = "10")   int    size,
            @RequestParam(defaultValue = "id")   String sort
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return ResponseEntity.ok(studentRepository.findAll(pageable));
    }

    // ----------------------------------------------------------------
    // GET /students/search?name=Ali  — recherche par nom
    // ----------------------------------------------------------------
    @GetMapping("/search")
    public ResponseEntity<List<Student>> search(@RequestParam String name) {
        List<Student> results = studentRepository.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok(results);
    }

    // ----------------------------------------------------------------
    // GET /students/{id}
    // ----------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
        return ResponseEntity.ok(student);
    }

    // ----------------------------------------------------------------
    // POST /students    — créer un étudiant via DTO
    // ----------------------------------------------------------------
    @PostMapping
    @Transactional
    public ResponseEntity<Student> create(@RequestBody @Valid StudentDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalStateException("Un étudiant avec l'email '" + dto.getEmail() + "' existe déjà");
        }
        Student student = new Student(dto.getName(), dto.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(studentRepository.save(student));
    }

    // ----------------------------------------------------------------
    // PUT /students/{id}   — mettre à jour un étudiant ⭐
    // ----------------------------------------------------------------
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Student> update(@PathVariable Long id,
                                          @RequestBody @Valid StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        // Si l'email change, vérifier qu'il n'est pas déjà pris par un autre
        if (!student.getEmail().equals(dto.getEmail())
                && studentRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalStateException("L'email '" + dto.getEmail() + "' est déjà utilisé");
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return ResponseEntity.ok(studentRepository.save(student));
    }

    // ----------------------------------------------------------------
    // DELETE /students/{id}
    // ----------------------------------------------------------------
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", id);
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
