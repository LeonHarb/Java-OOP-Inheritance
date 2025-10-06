// Assignment #6: Inheritance
// Challenge #2 by Leon Harb

public class TestCourseGrades {
    public static void main(String[] args) {
        // Create and fill the CourseGrades object
        CourseGrades course = new CourseGrades();

        // Lab Activity
        GradedActivity lab = new GradedActivity();
        lab.setScore(88);
        course.setLab(lab);

        // Pass/Fail Exam
        PassFailExam passFail = new PassFailExam(8, 10);  // 80%
        course.setFailExam(passFail);

        // Essay (Grammar, Spelling, Length, Content)
        Essay essay = new Essay(28, 18, 17, 27);  // total = 90
        course.setEssay(essay);

        // Final Exam
        FinalExam finalExam = new FinalExam(43, 50);  // 86%
        course.setFinalExam(finalExam);

        // Output results
        System.out.println(course.toString());
    }
}
