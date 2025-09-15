package com.ey.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity

public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "User ID is not empty")
    private Long userId;

    @NotNull(message = "Assessment ID is not empty")
    private Long assessmentId;

    @Min(value = 0, message = "Score cannot be negative")
    @Max(value = 100, message = "Score cannot exceed 100")
    private int score;

    private boolean passed;

    @PastOrPresent(message = "Submission time cannot be in the future")
    private LocalDateTime submittedAt;

   
    public Result() {}

    public Result(Long id, Long userId, Long assessmentId, int score, boolean passed, LocalDateTime submittedAt) {
        this.id = id;
        this.userId = userId;
        this.assessmentId = assessmentId;
        this.score = score;
        this.passed = passed;
        this.submittedAt = submittedAt;
    }

   
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(Long assessmentId) {
        this.assessmentId = assessmentId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isPassed() {
        return passed;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

	
}
