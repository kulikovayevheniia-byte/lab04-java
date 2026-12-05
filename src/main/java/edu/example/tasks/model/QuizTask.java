package edu.example.tasks.model;

public final class QuizTask extends LearningTask {
    public QuizTask(String name) { super(name); }

    @Override public int score(int points) {
        checkPoints(points);
        return Math.min(points, MAX_POINTS);
    }
}
