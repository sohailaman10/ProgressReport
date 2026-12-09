package DAY_7;

public class OOPS {
    public static void main(String[] args) {
        Student s = new Student();
        s.input(18, "Raja", 5.5);
        s.display();
    }
}

class Student {
    String name;
    int age;
    double height;

    void input(int age, String name, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }
}
