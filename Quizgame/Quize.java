package com.Quizgame;


	
	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.Scanner;

	public class Quize {
	    private ArrayList<Questions> questions;
	    private int score;
	    private Scanner scanner;

	    public Quize() {
	        questions = new ArrayList<>();
	        scanner = new Scanner(System.in);
	        score = 0;
	        loadQuestions();
	    }

	    private void loadQuestions() {
	        questions.add(new Questions("Which language is used for Android development?",
	                new String[]{"Python", "Java", "Swift", "C#"}, 1));

	        questions.add(new Questions("What does OOP stand for?",
	                new String[]{"Object Oriented Programming", "Original Operating Process", "Open Output Protocol", "Over Optimization Principle"}, 0));

	        questions.add(new Questions("Which keyword is used to inherit a class in Java?",
	                new String[]{"extends", "inherits", "super", "implements"}, 0));

	        questions.add(new Questions("Which of the following is NOT a Java primitive type?",
	                new String[]{"int", "String", "boolean", "double"}, 1));

	        questions.add(new Questions("Which company developed Java?",
	                new String[]{"Microsoft", "Sun Microsystems", "Apple", "IBM"}, 1));

	        Collections.shuffle(questions); 
	    }

	    public void start() {
	        System.out.println("===== JAVA QUIZ GAME =====");
	        for (int i = 0; i < questions.size(); i++) {
	            Questions q = questions.get(i);
	            q.displayQuestion();
	            int answer = getUserAnswer();
	            if (q.isCorrect(answer)) {
	                System.out.println("✅ Correct!");
	                score++;
	            } else {
	                System.out.println("❌ Incorrect!");
	            }
	        }

	        displayResult();
	        scanner.close();
	    }

	    private int getUserAnswer() {
	        int answer = 0;
	        boolean valid = false;
	        while (!valid) {
	            System.out.print("Enter your answer (1-4): ");
	            if (scanner.hasNextInt()) {
	                answer = scanner.nextInt();
	                if (answer >= 1 && answer <= 4) {
	                    valid = true;
	                } else {
	                    System.out.println("Please enter a number between 1 and 4.");
	                }
	            } else {
	                System.out.println("Invalid input. Please enter a number.");
	                scanner.next(); 
	            }
	        }
	        return answer;
	    }

	    private void displayResult() {
	        System.out.println("\n===== QUIZ FINISHED =====");
	        System.out.println("Your Score: " + score + "/" + questions.size());

	        if (score == questions.size()) {
	            System.out.println("🏆 Excellent! You're a Java Master!");
	        } else if (score >= questions.size() / 2) {
	            System.out.println("👍 Good job! Keep improving.");
	        } else {
	            System.out.println("📚 Try again and keep learning!");
	        }
	    }
	}


