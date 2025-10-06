// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class Tank extends Vehicle {
    private double armorWidth;

    public Tank() {
        super();
        this.armorWidth = 0.0;
    }

    public Tank(int year, double weight, double armorWidth) {
        super(year, weight);
        this.armorWidth = armorWidth;
    }

    public double getArmorWidth() {
        return armorWidth;
    }

    public void setArmorWidth(double armorWidth) {
        this.armorWidth = armorWidth;
    }

    @Override
    public String toString() {
        return super.toString() + " Armor Width: " + armorWidth;
    }
}

