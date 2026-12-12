package DAY_10;

class BankAccount {

    String name;
    int accountNumber;
    private double balance;

    // Constructor
    BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw method
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    // Display method
    void displayDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);
    }
}

public class Program1 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount("Sohail", 12345, 5000);

        System.out.println("Account Holder: " + b.name);
        System.out.println("Account Number: " + b.accountNumber);
        System.out.println("Initial Balance: 5000.0");

        b.deposit(2000);
        b.withdraw(1000);

        b.displayDetails();
    }
}
