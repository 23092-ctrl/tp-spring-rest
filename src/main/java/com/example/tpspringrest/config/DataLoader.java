package com.example.tpspringrest.config;

import com.example.tpspringrest.entity.Course;
import com.example.tpspringrest.entity.Enrollment;
import com.example.tpspringrest.entity.Student;
import com.example.tpspringrest.repository.CourseRepository;
import com.example.tpspringrest.repository.EnrollmentRepository;
import com.example.tpspringrest.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Charge des données de démonstration au démarrage de l'application.
 */
@Configuration
public class DataLoader {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Bean
    CommandLineRunner initDatabase(StudentRepository studentRepo,
                                   CourseRepository   courseRepo,
                                   EnrollmentRepository enrollmentRepo) {
        return args -> {
            log.info("=== Chargement des données initiales ===");

            // Étudiants
            Student ali   = studentRepo.save(new Student("Ali Benali",   "ali@example.com"));
            Student sara  = studentRepo.save(new Student("Sara Kadri",   "sara@example.com"));
            Student yacine = studentRepo.save(new Student("Yacine Amari", "yacine@example.com"));

            // Cours
            Course java   = courseRepo.save(new Course("Java Avancé",        "Programmation orientée objet avec Java 17"));
            Course spring = courseRepo.save(new Course("Spring Boot",         "Développement d'API REST avec Spring Boot 3"));
            Course sql    = courseRepo.save(new Course("Base de Données SQL", "Conception et administration des bases de données"));

            // Inscriptions
            enrollmentRepo.save(new Enrollment(ali,    java));
            enrollmentRepo.save(new Enrollment(ali,    spring));
            enrollmentRepo.save(new Enrollment(sara,   spring));
            enrollmentRepo.save(new Enrollment(sara,   sql));
            enrollmentRepo.save(new Enrollment(yacine, java));

            log.info("=== {} étudiants chargés ===", studentRepo.count());
            log.info("=== {} cours chargés ===",     courseRepo.count());
            log.info("=== {} inscriptions chargées ===", enrollmentRepo.count());
        };
    }
}
