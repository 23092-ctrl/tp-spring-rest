package com.example.tpspringrest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) pour Student.
 *
 * Pourquoi utiliser un DTO ?
 *  - Séparer le modèle de domaine (entité) de la représentation API.
 *  - Éviter d'exposer des champs sensibles ou des relations cycliques.
 *  - Valider les données d'entrée indépendamment de l'entité.
 */
public class StudentDTO {

    @NotBlank(message = "Le nom ne peut pas être vide")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
    private String name;

    @Email(message = "L'email doit être valide")
    @NotBlank(message = "L'email ne peut pas être vide")
    private String email;

    // Constructors
    public StudentDTO() {}

    public StudentDTO(String name, String email) {
        this.name  = name;
        this.email = email;
    }

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
