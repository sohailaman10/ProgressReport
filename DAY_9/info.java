package DAY_9;

class Car {

    String brand;
    String model;
    String color;
    int price;

    void displayCarDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
        System.out.println("Car Color: " + color);
        System.out.println("Car Price: " + price);
    }
}

public class info {
    public static void main(String[] args) {

        Car c = new Car();

        c.brand = "Toyota";
        c.model = "Fortuner";
        c.color = "Black";
        c.price = 3500000;

        c.displayCarDetails();
    }
}
