package com.Quizgame;

public class Questions {
	
	    private String questionText;
	    private String[] options;
	    private int correctOptionIndex; // 0-based index

	    public Questions(String questionText, String[] options, int correctOptionIndex) {
	        this.questionText = questionText;
	        this.options = options;
	        this.correctOptionIndex = correctOptionIndex;
	    }

	    public void displayQuestion() {
	        System.out.println("\n" + questionText);
	        for (int i = 0; i < options.length; i++) {
	            System.out.printf("%d. %s%n", i + 1, options[i]);
	        }
	    }

	    public boolean isCorrect(int userAnswer) {
	        return userAnswer == (correctOptionIndex + 1);
	    }
	}


