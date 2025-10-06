// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class Automobile extends Vehicle {
    private String licensePlate;
    private String make;

    public Automobile() {
        super();
        this.licensePlate = "unknown";
        this.make = "unknown";
    }

    public Automobile(int year, double weight, String licensePlate, String make) {
        super(year, weight);
        this.licensePlate = licensePlate;
        this.make = make;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setMake(String make) {
        this.make = make;
    }

    @Override
    public String toString() {
        return super.toString() + " License Plate: " + licensePlate + " Make: " + make;
    }
}

