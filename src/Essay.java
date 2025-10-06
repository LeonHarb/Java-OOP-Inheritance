// Assignment #6: Inheritance
// Challenge #1 by Leon Harb

public class Essay extends GradedActivity {
    private double grammar;   // 30 pts max
    private double spelling;  // 20 pts max
    private double length;    // 20 pts max
    private double content;   // 30 pts max

    public Essay(double grammar, double spelling, double length, double content) {
        this.grammar = grammar;
        this.spelling = spelling;
        this.length = length;
        this.content = content;

        double total = grammar + spelling + length + content;
        setScore(total);
    }

    public double getGrammar() {
        return grammar;
    }

    public double getSpelling() {
        return spelling;
    }

    public double getLength() {
        return length;
    }

    public double getContent() {
        return content;
    }
}
