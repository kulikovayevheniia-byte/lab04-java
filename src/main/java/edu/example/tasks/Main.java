package edu.example.tasks;

import edu.example.tasks.contract.Resubmittable;
import edu.example.tasks.model.ExamTask;
import edu.example.tasks.model.LearningTask;
import edu.example.tasks.model.ProjectTask;
import edu.example.tasks.model.QuizTask;

public class Main {
    public static void main(String[] args) {
        LearningTask[] tasks = {
            new QuizTask("Quiz"),
            new ProjectTask("Project"),
            new ExamTask("Exam")
        };
        for (LearningTask task : tasks)
            System.out.println(task.getName() + ": " + task.score(70));
        tasks[0].markCompleted();
        System.out.println("Completed: " + tasks[0].getCompleted());
        Resubmittable resubmittable = new ProjectTask("Project resubmit");
        System.out.println("Resubmitted: " + resubmittable.resubmitScore(70, 15));
    }
}
