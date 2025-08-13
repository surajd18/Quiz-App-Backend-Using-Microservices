package com.suraj.quiz_service.controller;

import com.suraj.quiz_service.model.QuizDTO;
import com.suraj.quiz_service.model.QuestionWrapper;
import com.suraj.quiz_service.model.Response;
import com.suraj.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO){
        return  quizService.createQuiz(quizDTO.getCategory(),quizDTO.getNumQuestion(),quizDTO.getTitle());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id){
        System.out.println("Get Question method called!!");
        return quizService.getQuizQuestion(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateresult(id,responses);
    }
}
