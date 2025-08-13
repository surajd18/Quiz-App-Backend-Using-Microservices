package com.suraj.question_service.service;


import com.suraj.question_service.model.Question;
import com.suraj.question_service.model.QuestionWrapper;
import com.suraj.question_service.model.Response;
import com.suraj.question_service.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;
    public List<Question> getAllQuestion() {
        return questionRepo.findAll();
    }

    public List<Question> getQuestionByCategory(String category) {
        return questionRepo.findByCategory(category);
    }

    public String addQuestion(Question question) {
        questionRepo.save(question);
        return "Success";
    }

    public String updateQuestion(int id, Question question) {
        return questionRepo.findById(id).map(oldQuestion ->{
            oldQuestion.setQuestionTitle(question.getQuestionTitle());
            oldQuestion.setCategory(question.getCategory());
            oldQuestion.setDifficultlevel(question.getDifficultlevel());
            oldQuestion.setOption1(question.getOption1());
            oldQuestion.setOption2(question.getOption2());
            oldQuestion.setOption3(question.getOption3());
            oldQuestion.setRightAnswer(question.getRightAnswer());

            questionRepo.save(oldQuestion);

            return "Question Updated Successfully!!";
        }).orElse("Qoestion Not Found!!");
    }

    public List<Integer> getQuestionForQuiz(String category, Integer numQ) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(category,numQ);
        return questions;
    }

    public List<QuestionWrapper> getQuestionById(List<Integer> ids) {
        List<Question> questions = new ArrayList<>();

        for (Integer id : ids){
            Question question = questionRepo.findById(id).get();
            questions.add(question);
        }

        List<QuestionWrapper> wrappers = new ArrayList<>();

        for (Question question : questions){
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());

            wrappers.add(wrapper);
        }

        return wrappers;
    }

    public Integer getScore(List<Response> responses) {
        int right =0;
        int i=0;
        for (Response response : responses){
            Question question = questionRepo.findById(response.getId()).get();
            if(question.getRightAnswer().equals(response.getResponse())) {
                right++;
            }
        }
        return right;
    }
}
