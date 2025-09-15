package com.ey.controller;
 
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.QuestionRequest;
import com.ey.entity.Options;
import com.ey.entity.Questions;
import com.ey.service.QuestionService;
 
@RestController
@RequestMapping("/questions")
public class QuestionController {
 
    private final QuestionService questionService;
 
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }
 
    @PostMapping
    public ResponseEntity<Questions> create(@RequestBody QuestionRequest request) {
        
        List<Options> optionEntities = request.getOptions().stream()
            .map(o -> new Options(null, o.getText()))
            .collect(Collectors.toList());
 
        Questions question = new Questions();
        question.setText(request.getText());
        question.setOptions(optionEntities);
        question.setCorrectOption(request.getCorrectOption());

        question.setTags(request.getTags()); 
        System.out.println("correctOption:"+question.getCorrectOption());
        Questions saved = questionService.createQuestion(question);
        return ResponseEntity.ok(saved);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Questions> getById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }
 
    @GetMapping
    public ResponseEntity<List<Questions>> getAll() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Questions> update(@PathVariable Long id, @RequestBody QuestionRequest request) {
        List<Options> optionEntities = request.getOptions().stream()
            .map(o -> new Options(null, o.getText()))
            .collect(Collectors.toList());
 
        Questions question = new Questions();
        question.setText(request.getText());
        question.setOptions(optionEntities);
        question.setCorrectOption(request.getCorrectOption());
        
        question.setTags(request.getTags());
 
        Questions updated = questionService.updateQuestion(id, question);
        return ResponseEntity.ok(updated);
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok("Question deleted successfully");
    }
}
 