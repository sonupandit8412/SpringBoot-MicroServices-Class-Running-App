package com.hp.controller;

import java.util.List;

public class SurveyResponse {
    private List<Integer> selectedAnswers;

    public List<Integer> getSelectedAnswers() {
        return selectedAnswers;
    }

    public void setSelectedAnswers(List<Integer> selectedAnswers) {
        this.selectedAnswers = selectedAnswers;
    }
}
