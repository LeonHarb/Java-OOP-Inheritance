// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class Truck extends Automobile {
    private double towCapacity;

    public Truck() {
        super();
        this.towCapacity = 0.0;
    }

    public Truck(int year, double weight, String licensePlate, String make, double towCapacity) {
        super(year, weight, licensePlate, make);
        this.towCapacity = towCapacity;
    }

    public double getTowCapacity() {
        return towCapacity;
    }

    public void setTowCapacity(double towCapacity) {
        this.towCapacity = towCapacity;
    }

    @Override
    public String toString() {
        return super.toString() + " Tow Capacity: " + towCapacity;
    }
}