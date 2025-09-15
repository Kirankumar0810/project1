package com.ey.service;
 
import com.ey.entity.Questions;
import java.util.List;
 
public interface QuestionService {
    Questions createQuestion(Questions question);
    Questions getQuestionById(Long id);
    List<Questions> getAllQuestions();
    Questions updateQuestion(Long id, Questions question);
    void deleteQuestion(Long id);
}
 