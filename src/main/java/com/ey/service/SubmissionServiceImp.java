package com.ey.service;
 
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ey.dto.SubmitAnswer;
import com.ey.dto.SubmitRequest;
import com.ey.entity.Questions;
import com.ey.entity.Result;
import com.ey.repository.QuestionRepo;
import com.ey.repository.SubmissionRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
 
@Service
public class SubmissionServiceImp implements SubmissionService {
 
    private final QuestionRepo questionRepo;
    private final SubmissionRepo resultRepo;
    private final ObjectMapper mapper = new ObjectMapper();
 
    public SubmissionServiceImp(QuestionRepo questionRepo, SubmissionRepo resultRepo) {
        this.questionRepo = questionRepo;
        this.resultRepo = resultRepo;
    }
 
    @Override
    public Result submit(long assessmentId, long userId, SubmitRequest req) {
        List<Map<String, Object>> details = new ArrayList<>();
        int correct = 0;
 
        for (SubmitAnswer a : req.getAnswers()) {
            Questions q = questionRepo.findById(a.getQuestionId())
                    .orElseThrow(() -> new IllegalArgumentException("Question not found: " + a.getQuestionId()));
 
            boolean isCorrect = q.getCorrectOption().equals(a.getSelectOptionIndex());
 
            Map<String, Object> detail = new HashMap<>();
            detail.put("questionId", q.getId());
            detail.put("correct", isCorrect);
            details.add(detail);
 
            if (isCorrect) correct++;
        }
 
        int score = (int) Math.round(correct * 100.0 / Math.max(1, req.getAnswers().size()));
        boolean passed = score >= 60;
 
        try {
            String json = mapper.writeValueAsString(details);
 
            Result result = new Result();
            result.setUserId(userId);
            result.setAssessmentId(assessmentId);
            result.setScore(score);
            result.setPassed(passed);
           ;
            result.setSubmittedAt(LocalDateTime.now());
 
            return resultRepo.save(result);
        } catch (Exception ex) {
            throw new RuntimeException("Error saving submission", ex);
        }
    }

	
}
 