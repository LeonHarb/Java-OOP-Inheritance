// Assignment #6: Inheritance
// Challenge #2 by Leon Harb 

public class PassFailExam extends GradedActivity {
    private double score;
    private final double PASSING_SCORE = 70;

    public PassFailExam(int questionsCorrect, int totalQuestions) {
        score = ((double) questionsCorrect / totalQuestions) * 100;
        setScore(score);
    }

    public String getPassFailStatus() {
        return getScore() >= PASSING_SCORE ? "Pass" : "Fail";
    }
}
