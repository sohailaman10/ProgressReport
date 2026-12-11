package DAY_9;

class Bank {
    void display(String name, int id, int salary) {
        System.out.println("holder Name: " + name);
        System.out.println("Account Number: " + id);
        System.out.println("balance: " + salary);
    }
}

public class Bank_details {
    public static void main(String[] args) {
        String name = "Sohail aman";
        int id = 12312;
        int salary = 567;

        Bank b = new Bank();

        b.display(name, id, salary);
    }
}
