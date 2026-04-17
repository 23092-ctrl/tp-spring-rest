package com.example.tpspringrest.controller;

import com.example.tpspringrest.dto.CourseDTO;
import com.example.tpspringrest.entity.Course;
import com.example.tpspringrest.exception.ResourceNotFoundException;
import com.example.tpspringrest.repository.CourseRepository;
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
 * REST Controller pour la gestion des cours.
 */
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // ----------------------------------------------------------------
    // GET /courses  (paginé)
    // ----------------------------------------------------------------
    @GetMapping
    public ResponseEntity<Page<Course>> getAll(
            @RequestParam(defaultValue = "0")    int    page,
            @RequestParam(defaultValue = "10")   int    size,
            @RequestParam(defaultValue = "id")   String sort
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return ResponseEntity.ok(courseRepository.findAll(pageable));
    }

    // ----------------------------------------------------------------
    // GET /courses/search?title=Java
    // ----------------------------------------------------------------
    @GetMapping("/search")
    public ResponseEntity<List<Course>> search(@RequestParam String title) {
        return ResponseEntity.ok(courseRepository.findByTitleContainingIgnoreCase(title));
    }

    // ----------------------------------------------------------------
    // GET /courses/{id}
    // ----------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
        return ResponseEntity.ok(course);
    }

    // ----------------------------------------------------------------
    // POST /courses
    // ----------------------------------------------------------------
    @PostMapping
    @Transactional
    public ResponseEntity<Course> create(@RequestBody @Valid CourseDTO dto) {
        Course course = new Course(dto.getTitle(), dto.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(courseRepository.save(course));
    }

    // ----------------------------------------------------------------
    // PUT /courses/{id}
    // ----------------------------------------------------------------
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Course> update(@PathVariable Long id,
                                          @RequestBody @Valid CourseDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        return ResponseEntity.ok(courseRepository.save(course));
    }

    // ----------------------------------------------------------------
    // DELETE /courses/{id}
    // ----------------------------------------------------------------
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course", id);
        }
        courseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
