package com.suraj.quiz_service.service;


import com.suraj.quiz_service.fiegn.QuizInterface;
import com.suraj.quiz_service.model.Question;
import com.suraj.quiz_service.model.Quiz;
import com.suraj.quiz_service.model.QuestionWrapper;
import com.suraj.quiz_service.model.Response;
import com.suraj.quiz_service.repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    QuizInterface quizInterface;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        //call the generate url - RestTemplate http://localhost:8080/question/generate
        List<Integer> questions = quizInterface.generateQuestionForQuiz(category,numQ).getBody();
        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setQuestionIds(questions);

        quizRepo.save(quiz);
        return new ResponseEntity<String>("Successfully Created Quiz!!", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
        Quiz quiz = quizRepo.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questionForUser = quizInterface.getQuestionsById(questionIds);
        return questionForUser;
    }

    public ResponseEntity<Integer> calculateresult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;
    }
}
