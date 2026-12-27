package DAY_13;

import java.util.Scanner;

class Employee {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    int Anual() {
        return salary * 12;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee salary: " + salary);
        System.out.println("Anual salary: " + Anual());
        System.out.println("Sohail aman");
        System.out.println("HELLO MY DEAR welcome");
        System.out.println("SOhial aman");
    }

}

public class EmployeeMangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id = sc.nextInt();
        String name = sc.nextLine();
        sc.nextLine();
        int salary = sc.nextInt();

        Employee e = new Employee(id, name, salary);

        e.display();

        sc.close();

    }
}
