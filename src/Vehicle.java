// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class Vehicle {
    private int year;
    private double weight;

    public Vehicle() {
        this.year = 0;
        this.weight = 2000.0;
    }

    public Vehicle(int year, double weight) {
        this.year = year;
        this.weight = weight;
    }

    public int getYear() {
        return year;
    }

    public double getWeight() {
        return weight;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String toString() {
        return "Year: " + year + " Weight: " + weight;
    }
}
