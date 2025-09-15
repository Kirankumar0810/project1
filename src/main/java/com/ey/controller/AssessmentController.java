package com.ey.controller;
 
import com.ey.entity.Assessment;
import com.ey.entity.Questions;
import com.ey.dto.AssessmentRequest;
import com.ey.service.AssessmentService;
import com.ey.repository.QuestionRepo;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/assessments")
public class AssessmentController {
 
    private final AssessmentService assessmentService;
    private final QuestionRepo questionRepository; 
 
    public AssessmentController(AssessmentService assessmentService, QuestionRepo questionRepository) {
        this.assessmentService = assessmentService;
        this.questionRepository = questionRepository;
    }
 
    @PostMapping
    public ResponseEntity<Assessment> create(@RequestBody AssessmentRequest request) {
       
        List<Questions> questions = questionRepository.findAllById(request.getQuestionIds());
 
        Assessment assessment = new Assessment();
        assessment.setTitle(request.getTitle());
        assessment.setDescription(request.getDescription());
        assessment.setCategory(request.getCategory());
        assessment.setDurationMinutes(request.getDurationMinutes());
        assessment.setQuestions(questions);
        assessment.setAssignedUserIds(request.getAssignedUserIds());
 
        Assessment saved = assessmentService.createAssessment(assessment);
        return ResponseEntity.ok(saved);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Assessment> getById(@PathVariable Long id) {
        return ResponseEntity.ok(assessmentService.getAssessmentById(id));
    }
 
    @GetMapping
    public ResponseEntity<List<Assessment>> getAll() {
        return ResponseEntity.ok(assessmentService.getAllAssessments());
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Assessment> update(@PathVariable Long id, @RequestBody AssessmentRequest request) {
        List<Questions> questions = questionRepository.findAllById(request.getQuestionIds());
        Assessment assessment = new Assessment();
        assessment.setTitle(request.getTitle());
        assessment.setDescription(request.getDescription());
        assessment.setCategory(request.getCategory());
        assessment.setDurationMinutes(request.getDurationMinutes());
        assessment.setQuestions(questions);
        assessment.setAssignedUserIds(request.getAssignedUserIds());
 
        Assessment updated = assessmentService.updateAssessment(id, assessment);
        return ResponseEntity.ok(updated);
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        assessmentService.deleteAssessment(id);
        return ResponseEntity.ok("Assessment deleted successfully");
    }
}
 