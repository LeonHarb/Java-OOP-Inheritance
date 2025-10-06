// Assignment #6: Inheritance
// Challenge #3 by Leon Harb

public class TestVehicle {
    public static void main(String[] args) {
        Car honda = new Car(2006, 2100.56, "1RT245", "Honda", 5);
        Truck dodge = new Truck(2009, 2500.45, "2tU123", "Dodge", 1200.0);
        Tank tank = new Tank(2011, 7000.56, 4.56);

        System.out.println(honda);
        System.out.println(dodge);
        System.out.println(tank);
    }
}
