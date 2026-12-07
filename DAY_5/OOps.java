package DAY_5;

class Student {
    String name;
    int age;
    double height;

    void study() {
        System.out.println("Studying");
    }

    void sleeping() {
        System.out.println("Sleeping");
    }
}

public class OOps {
    public static void main(String[] args) {
        Student st = new Student();

        st.name = "Sohail Aman";
        st.age = 18;
        st.height = 25.9;

        System.out.println(st.name);
        System.out.println(st.age);
        System.out.println(st.height);
        st.study();
        st.sleeping();

    }
}
