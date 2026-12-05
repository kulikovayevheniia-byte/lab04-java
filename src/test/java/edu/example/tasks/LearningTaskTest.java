package edu.example.tasks;

import edu.example.tasks.contract.Resubmittable;
import edu.example.tasks.model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LearningTaskTest {
    // 1. Перший підтип
    @Test void quizScoreEqualsPoints() {
        assertEquals(70, new QuizTask("Quiz").score(70));
    }

    // 2. Другий підтип
    @Test void projectAddsTwentyAndCapsAtHundred() {
        LearningTask project = new ProjectTask("Project");
        assertEquals(90, project.score(70));
        assertEquals(100, project.score(90));
    }

    // 3. Поліморфний виклик через базовий тип
    @Test void dispatchViaBaseType() {
        LearningTask[] tasks = { new QuizTask("Quiz"), new ProjectTask("Project"), new ExamTask("Exam") };
        assertEquals(50, tasks[0].score(50));
        assertEquals(70, tasks[1].score(50));
        assertEquals(50, tasks[2].score(50));
        assertEquals(10, tasks[2].score(20));
    }

    // 4. Граничні дані
    @Test void boundaryPointsKeepInvariant() {
        assertEquals(0, new QuizTask("Quiz").score(0));
        assertEquals(100, new QuizTask("Quiz").score(100));
        assertEquals(20, new ProjectTask("Project").score(0));
        assertEquals(100, new ProjectTask("Project").score(80));
        assertEquals(100, new ProjectTask("Project").score(100));
        assertEquals(0, new ExamTask("Exam").score(0));
        assertEquals(19, new ExamTask("Exam").score(39));
        assertEquals(40, new ExamTask("Exam").score(40));
    }

    // 5. Некоректні дані: однозначна реакція, стан не пошкоджено
    @Test void invalidPointsDoNotChangeState() {
        LearningTask task = new QuizTask("Quiz");
        int before = task.getCompleted();
        assertThrows(IllegalArgumentException.class, () -> task.score(-1));
        assertThrows(IllegalArgumentException.class, () -> task.score(101));
        assertEquals(before, task.getCompleted());
        task.markCompleted();
        assertEquals(before + 1, task.getCompleted());
    }

    // 6. Спільний контракт / LSP: усі підтипи
    @Test void allSubtypesRespectBasicContract() {
        LearningTask[] tasks = { new QuizTask("Quiz"), new ProjectTask("Project"), new ExamTask("Exam") };
        for (LearningTask task : tasks) {
            for (int p = 0; p <= 100; p++) {
                int s = task.score(p);
                assertTrue(s >= 0 && s <= 100);
            }
            assertThrows(IllegalArgumentException.class, () -> task.score(-1));
            assertThrows(IllegalArgumentException.class, () -> task.score(101));
        }
    }

    // Додатково: окремий інтерфейс
    @Test void resubmissionIsSeparateContract() {
        Resubmittable project = new ProjectTask("Project");
        assertEquals(75, project.resubmitScore(70, 15));
        assertEquals(0, project.resubmitScore(0, 100));
        assertThrows(IllegalArgumentException.class, () -> project.resubmitScore(70, -1));
    }

    // Додатково: початковий стан
    @Test void constructorRejectsInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> new QuizTask(" "));
        assertThrows(IllegalArgumentException.class, () -> new QuizTask(null));
    }
}
