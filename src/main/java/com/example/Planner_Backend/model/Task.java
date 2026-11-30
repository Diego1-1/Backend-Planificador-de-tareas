package com.example.Planner_Backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la tarea es obligatorio")
    @Size(min = 9, max = 120, message = "El nombre debe tener más de 8 caracteres")
    @Column(nullable = false, length = 120)
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 16, max = 500, message = "La descripción debe tener más de 15 caracteres")
    @Column(length = 500)
    private String description;

    @NotBlank(message = "El responsable es obligatorio")
    @Size(min = 9, max = 100, message = "El responsable debe tener más de 8 caracteres")
    @Column(name = "assigned_to", nullable = false, length = 100)
    private String assignedTo;

    @NotNull(message = "La fecha límite es obligatoria")
    @FutureOrPresent(message = "La fecha límite no puede ser anterior a la fecha actual")
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 30)
    private String status;

    public Task() {
    }

    public Task(String name, String description, String assignedTo, LocalDate dueDate, String status) {
        this.name = name;
        this.description = description;
        this.assignedTo = assignedTo;
        this.dueDate = dueDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}