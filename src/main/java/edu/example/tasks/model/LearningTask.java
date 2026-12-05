package edu.example.tasks.model;

public abstract class LearningTask {
    public static final int MAX_POINTS = 100;

    private final String name;
    private int completed;

    protected LearningTask(String name) { this(name, 0); }

    protected LearningTask(String name, int completed) {
        if (name == null || name.isBlank() || completed < 0)
            throw new IllegalArgumentException("Invalid initial state");
        this.name = name;
        this.completed = completed;
    }

    public final String getName() { return name; }
    public final int getCompleted() { return completed; }
    public final void markCompleted() { completed++; }

    /** Інваріант вхідних даних: 0 <= points <= 100. */
    protected final void checkPoints(int points) {
        if (points < 0 || points > MAX_POINTS)
            throw new IllegalArgumentException("points");
    }

    /** Поліморфна операція: результат завжди в діапазоні 0..100. */
    public abstract int score(int points);
}
