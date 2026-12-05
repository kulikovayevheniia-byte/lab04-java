package edu.example.tasks.contract;

/** Додаткова можливість: повторна здача з штрафом. Не є частиною базового контракту. */
public interface Resubmittable {
    int resubmitScore(int points, int penalty);
}
