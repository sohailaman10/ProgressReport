package DAY_13;

import java.util.Scanner;

class Student {
    String name;
    int roll;
    int marks1;
    int marks2;
    int marks3;

    Student(String name, int roll, int marks1, int marks2, int marks3) {
        this.name = name;
        this.roll = roll;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    int cal() {
        return marks1 + marks2 + marks3;
    }

    double avg() {
        return cal() / 3.0;
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Roll NUmber: " + roll);
        System.out.println("Subject 1: " + marks1);
        System.out.println("Subject 2: " + marks2);
        System.out.println("Subject 3: " + marks3);
        System.out.println("Sohail aman");
        System.out.println("Total Marks: " + cal());
        System.out.println("Average marks: " + avg());
        System.out.println("Hello world");
    }
}

public class Student_managment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int roll = sc.nextInt();
        int marks1 = sc.nextInt();
        int marks2 = sc.nextInt();
        int marks3 = sc.nextInt();

        Student s = new Student(name, roll, marks1, marks2, marks3);

        s.display();

        sc.close();
    }
}
