package com.example.tpspringrest.dto;

import java.time.LocalDate;

/**
 * DTO de réponse représentant une inscription (vue API).
 */
public class EnrollmentResponseDTO {

    private Long enrollmentId;
    private Long studentId;
    private String studentName;
    private Long courseId;
    private String courseTitle;
    private LocalDate enrolledAt;

    // Constructors
    public EnrollmentResponseDTO() {}

    public EnrollmentResponseDTO(Long enrollmentId, Long studentId, String studentName,
                                  Long courseId, String courseTitle, LocalDate enrolledAt) {
        this.enrollmentId = enrollmentId;
        this.studentId    = studentId;
        this.studentName  = studentName;
        this.courseId     = courseId;
        this.courseTitle  = courseTitle;
        this.enrolledAt   = enrolledAt;
    }

    // Getters & Setters
    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }

    public LocalDate getEnrolledAt() { return enrolledAt; }
    public void setEnrolledAt(LocalDate enrolledAt) { this.enrolledAt = enrolledAt; }
}
