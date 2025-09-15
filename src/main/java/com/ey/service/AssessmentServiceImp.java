package com.ey.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ey.entity.Assessment;
import com.ey.exceptions.ResourceNotFoundException;
import com.ey.repository.AssessmentRepo;
 
@Service
public class AssessmentServiceImp implements AssessmentService {
 
    private AssessmentRepo assessmentRepo ;
 
    public AssessmentServiceImp(AssessmentRepo assessmentRepo) {
        this.assessmentRepo = assessmentRepo;
    }
 
    @Override
    public Assessment createAssessment(Assessment assessment) {
        return assessmentRepo.save(assessment);
    }
 
    @Override
    public Assessment getAssessmentById(Long id) {
        return assessmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found with id " + id));
    }
 
    @Override
    public List<Assessment> getAllAssessments() {
        return assessmentRepo.findAll();
    }
 
    @Override
    public Assessment updateAssessment(Long id, Assessment assessment) {
        Assessment existing = getAssessmentById(id);
        existing.setTitle(assessment.getTitle());
        existing.setDescription(assessment.getDescription());
        existing.setCategory(assessment.getCategory());
        existing.setDurationMinutes(assessment.getDurationMinutes());
        existing.setQuestions(assessment.getQuestions());
        existing.setAssignedUserIds(assessment.getAssignedUserIds());
        return assessmentRepo.save(existing);
    }
 
    @Override
    public void deleteAssessment(Long id) {
        assessmentRepo.deleteById(id);
    }

}
 