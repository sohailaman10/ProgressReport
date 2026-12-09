package DAY_7;

class Car {
    String brand;
    String model;
    double price;

    void displayDetails() {
        System.out.println("Car Details");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}

public class Startig {
    public static void main(String[] args) {

        Car c = new Car();

        c.brand = "BMW";
        c.model = "M4";
        c.price = 7500000;

        c.displayDetails();
    }
}
