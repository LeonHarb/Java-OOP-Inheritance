// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class Car extends Automobile {
    private int maxPassengers;

    public Car() {
        super();
        this.maxPassengers = 4;
    }

    public Car(int year, double weight, String licensePlate, String make, int maxPassengers) {
        super(year, weight, licensePlate, make);
        this.maxPassengers = maxPassengers;
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    public void setMaxPassengers(int maxPassengers) {
        this.maxPassengers = maxPassengers;
    }

    @Override
    public String toString() {
        return super.toString() + " MaxPassengers: " + maxPassengers;
    }
}
