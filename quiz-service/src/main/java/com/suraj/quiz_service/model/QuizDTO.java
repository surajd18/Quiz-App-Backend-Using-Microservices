package com.suraj.quiz_service.model;

import lombok.Data;

@Data
public class QuizDTO {

    private String category;
    private Integer numQuestion;
    private String title;
}
