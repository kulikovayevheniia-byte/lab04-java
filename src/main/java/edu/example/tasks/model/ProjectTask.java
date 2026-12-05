package edu.example.tasks.model;

import edu.example.tasks.contract.Resubmittable;

public final class ProjectTask extends LearningTask implements Resubmittable {
    public ProjectTask(String name) { super(name); }

    @Override public int score(int points) {
        checkPoints(points);
        return Math.min(20 + points, MAX_POINTS);
    }

    @Override public int resubmitScore(int points, int penalty) {
        if (penalty < 0) throw new IllegalArgumentException("penalty");
        return Math.max(score(points) - penalty, 0);
    }
}
