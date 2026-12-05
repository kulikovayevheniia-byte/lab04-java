package edu.example.tasks.model;

public final class ExamTask extends LearningTask {
    private static final int PASS_THRESHOLD = 40;

    public ExamTask(String name) { super(name); }

    /** Нижче порогу 40 балів результат зменшується вдвічі (цілочисельно). */
    @Override public int score(int points) {
        checkPoints(points);
        return points < PASS_THRESHOLD ? points / 2 : points;
    }
}
