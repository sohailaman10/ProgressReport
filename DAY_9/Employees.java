package DAY_9;

class details {
    void display(String name, int id, int salary) {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Annuaal salary: " + (salary * 12));
    }
}

public class Employees {
    public static void main(String[] args) {
        String name = "Sohial Aman";
        int roll = 101;
        int age = 45000;

        details s = new details();

        s.display(name, roll, age);
    }
}
