package DAY_9;

class student {
    void display(String name, int roll, int age) {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + roll);
        System.out.println("Age: " + age);
    }
}

public class Student_Details {
    public static void main(String[] args) {
        String name = "Sohial Aman";
        int roll = 23;
        int age = 21;

        student s = new student();

        s.display(name, roll, age);

    }
}
