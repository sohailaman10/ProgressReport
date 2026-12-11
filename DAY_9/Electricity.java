package DAY_9;

class Bill {
    void display(String name, int id, int salary) {
        System.out.println("Electricity Name: " + name);
        System.out.println("Electricity meter Number: " + id);
        System.out.println("Electricity Consumes: " + (salary * 9));
    }
}

public class Electricity {
    public static void main(String[] args) {
        String name = "Sohial Aman";
        int meter = 1765389276;
        int unit = 453;

        Bill s = new Bill();

        s.display(name, meter, unit);
    }
}
