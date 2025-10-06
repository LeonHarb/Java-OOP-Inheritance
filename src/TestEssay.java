// Assignment #6: Inheritance
// Challenge #1 by Leon Harb

import java.util.Scanner;

public class TestEssay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter scores for the essay:");
        
        System.out.print("Grammar (0–30): ");
        double grammar = scanner.nextDouble();
        
        System.out.print("Spelling (0–20): ");
        double spelling = scanner.nextDouble();
        
        System.out.print("Correct Length (0–20): ");
        double length = scanner.nextDouble();
        
        System.out.print("Content (0–30): ");
        double content = scanner.nextDouble();

        Essay essay = new Essay(grammar, spelling, length, content);

        System.out.println("\nEssay Details:");
        System.out.println("Grammar: " + essay.getGrammar());
        System.out.println("Spelling: " + essay.getSpelling());
        System.out.println("Length: " + essay.getLength());
        System.out.println("Content: " + essay.getContent());
        System.out.println("Total Score: " + essay.getScore());
        System.out.println("Grade: " + essay.getGrade());   
       
        scanner.close();
    }
}
