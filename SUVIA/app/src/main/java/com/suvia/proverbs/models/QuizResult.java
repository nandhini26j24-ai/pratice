package com.suvia.proverbs.models;

/**
 * Simple model class representing one saved quiz attempt result.
 */
public class QuizResult {

    private final int id;
    private final int score;
    private final int totalQuestions;
    private final long completedAt;

    public QuizResult(int id, int score, int totalQuestions, long completedAt) {
        this.id = id;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.completedAt = completedAt;
    }

    public int getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public long getCompletedAt() {
        return completedAt;
    }
}
