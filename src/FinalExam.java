// Assignment #6: Inheritance
// Challenge #2 by Leon Harb 

public class FinalExam extends GradedActivity {
    private double score;

    public FinalExam(int questionsCorrect, int totalQuestions) {
        score = ((double) questionsCorrect / totalQuestions) * 100;
        setScore(score);
    }
}
