package DAY_9;

class Bill {
    void display(String name, int id, int quantity, int price) {
        System.out.println("Product name: " + name);
        System.out.println("Product ID: " + id);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + (price * quantity));
    }
}

public class ProductBilling {
    public static void main(String[] args) {

        String name = "Charkar Gold";
        int id = 143;
        int quantity = 2;
        int price = 109;

        Bill b = new Bill();
        b.display(name, id, quantity, price);
    }
}