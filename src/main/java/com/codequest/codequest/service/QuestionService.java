
package com.codequest.codequest.service;

import com.codequest.codequest.model.Question;
import com.codequest.codequest.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public Question addQuestion(Question question) {
        return questionRepository.save(question);
    }

    public List<Question> getQuestionsByCode(String code) {
        return questionRepository.findByCode(code);
    }

    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

    public Question updateQuestion(Long id, Question updatedQuestion) {
        Question existingQuestion = questionRepository.findById(id).orElseThrow(() -> new RuntimeException("Question not found"));
        existingQuestion.setCode(updatedQuestion.getCode());
        existingQuestion.setQuestion(updatedQuestion.getQuestion());
        existingQuestion.setOptions(updatedQuestion.getOptions());
        existingQuestion.setCorrectOptionIndex(updatedQuestion.getCorrectOptionIndex());
        return questionRepository.save(existingQuestion);
    }
}
