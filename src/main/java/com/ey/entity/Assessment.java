package com.ey.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.List;

@Entity

public class Assessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 5, message = "Title must be atleast  than 5 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 100, message = "Description must be atleast than 100 characters")
    private String description;

    @NotBlank(message = "Category is required")
    @Size(max = 50, message = "Category must be less than 50 characters")
    private String category;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 300, message = "Duration must not exceed 300 minutes")
    private Integer durationMinutes;

    @OneToMany(cascade = CascadeType.MERGE)
    private List<Questions> questions;

    @ElementCollection
    @CollectionTable(
        name = "assessment_user_ids",
        joinColumns = @JoinColumn(name = "assessment_id")
    )
    @Column(name = "user_id")
    private List<Long> assignedUserIds;

   
    public Assessment() {}

    public Assessment(Long id, String title, String description, String category, Integer durationMinutes,
                      List<Questions> questions, List<Long> assignedUserIds) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.questions = questions;
        this.assignedUserIds = assignedUserIds;
    }

   
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public List<Questions> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Questions> questions) {
        this.questions = questions;
    }

    public List<Long> getAssignedUserIds() {
        return assignedUserIds;
    }

    public void setAssignedUserIds(List<Long> assignedUserIds) {
        this.assignedUserIds = assignedUserIds;
    }
}
