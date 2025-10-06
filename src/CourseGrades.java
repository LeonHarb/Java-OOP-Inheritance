// Assignment #6: Inheritance
// Challenge #2 by Leon Harb 

public class CourseGrades {
    private GradedActivity[] grades;

    public CourseGrades() {
        grades = new GradedActivity[4];
    }

    public void setLab(GradedActivity lab) {
        grades[0] = lab;
    }

    public void setFailExam(PassFailExam exam) {
        grades[1] = exam;
    }

    public void setEssay(Essay essay) {
        grades[2] = essay;
    }

    public void setFinalExam(FinalExam finalExam) {
        grades[3] = finalExam;
    }

    @Override
    public String toString() {
        return "Lab Score: " + grades[0].getScore() + " Grade: " + grades[0].getGrade() + "\n" +
               "Pass/Fail Exam Score: " + grades[1].getScore() + " Grade: " + grades[1].getGrade() + "\n" +
               "Essay Score: " + grades[2].getScore() + " Grade: " + grades[2].getGrade() + "\n" +
               "Final Exam Score: " + grades[3].getScore() + " Grade: " + grades[3].getGrade();
    }
}
