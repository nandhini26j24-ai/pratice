package com.suvia.proverbs.models;

/**
 * Simple model class representing one 4-option multiple-choice quiz question.
 */
public class QuizQuestion {

    private final String question;
    private final String type;
    private final String[] options;
    private final int correctIndex;
    private final String explanation;

    public QuizQuestion(String question,
                        String type,
                        String optionA,
                        String optionB,
                        String optionC,
                        String optionD,
                        int correctIndex,
                        String explanation) {
        this.question = question;
        this.type = type;
        this.options = new String[]{optionA, optionB, optionC, optionD};
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getQuestion() {
        return question;
    }

    public String getType() {
        return type;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }
}
