package DAY_9;

class phone {
    void display(String brand, String Moblie, int price) {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("mobile model: " + Moblie);
        System.out.println("Price : " + price);
    }
}

public class Moblie {
    public static void main(String[] args) {
        String name = "Apple";
        String model = "13X";
        int price = 50000;

        phone s = new phone();

        s.display(name, model, price);
    }
}
