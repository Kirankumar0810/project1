package com.ey.service;
 

import java.util.List;

import org.springframework.stereotype.Service;

import com.ey.entity.Questions;
import com.ey.exceptions.ResourceNotFoundException;
import com.ey.repository.QuestionRepo;
 
@Service
public class QuestionServiceImp implements QuestionService {
 
    private final QuestionRepo questionRepo;
 
    public QuestionServiceImp(QuestionRepo questionRepo) {
        this.questionRepo = questionRepo;
    }
 
    @Override
    public Questions createQuestion(Questions question) {
    	System.out.println("Service:correctOption is "+question.getCorrectOption());
        return questionRepo.save(question);
    }
 
    @Override
    public Questions getQuestionById(Long id) {
        return questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id " + id));
    }
 
    @Override
    public List<Questions> getAllQuestions() {
        return questionRepo.findAll();
    }
 
    @Override
    public Questions updateQuestion(Long id, Questions question) {
        Questions existing = getQuestionById(id);
        existing.setText(question.getText());
        existing.setCorrectOption(question.getCorrectOption());
        existing.setCorrectOption(question.getCorrectOption());
        existing.setTags(question.getTags());
        return questionRepo.save(existing);
    }
 
    @Override
    public void deleteQuestion(Long id) {
        questionRepo.deleteById(id);
    }
}
 