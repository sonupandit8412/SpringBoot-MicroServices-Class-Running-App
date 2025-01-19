package com.hp.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class UserResponse1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String questionText;
    private int optionValue;
    private int option1Value;

    public UserResponse1() {
    }

    public UserResponse1(String questionText, int optionValue, int option1Value) {
        this.questionText = questionText;
        this.optionValue = optionValue;
        this.option1Value = option1Value;
    }

    public Long getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public int getOptionValue() {
        return optionValue;
    }

    public int getOption1Value() {
        return option1Value;
    }

	@Override
	public String toString() {
		return "UserResponse1 [id=" + id + ", questionText=" + questionText + ", optionValue=" + optionValue
				+ ", option1Value=" + option1Value + "]";
	}
    
}