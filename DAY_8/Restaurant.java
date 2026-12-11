package DAY_8;

import java.util.Scanner;

class Bill {
    void showName(String name) {
        System.out.println("Customer Name: " + name);
    }

    void customerBill(int bill1) {
        System.out.println("First Bill: " + bill1);
    }

    void customerBill(int bill1, int bill2) {
        System.out.println("Second Bill: " + bill1 + bill2);
    }

    void customerBill(int bill1, int bill2, int bill3) {
        System.out.println("Third Bill" + bill1 + bill2 + bill3);
    }
}

public class Restaurant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int bill1 = sc.nextInt();
        int bill2 = sc.nextInt();
        int bill3 = sc.nextInt();

        Bill b = new Bill();
        b.showName(name);
        b.customerBill(bill1);
        b.customerBill(bill2);
        b.customerBill(bill3);

        sc.close();
    }
}
