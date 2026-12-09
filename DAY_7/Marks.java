package DAY_7;

import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        int num = sc.nextInt();
        s.check(num);
    }
}

class Student {
    void check(int marks) {
        String message;

        if (marks >= 60) {
            message = "Eligible";
        } else {
            message = "Not eligible";
        }

        System.out.println(message);
    }
}
