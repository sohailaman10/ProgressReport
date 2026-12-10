package DAY_8;

class Addition {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    double add(double a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b, double c) {
        return a + b + c;
    }

    double add(int a, int b, double c) {
        return a + b + c;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Addition ad = new Addition();
        System.out.println(ad.add(10, 10));
        System.out.println(ad.add(10, 25.5, 7.7));
        System.out.println(ad.add(7.7, 7));
        System.out.println(ad.add(50.99, 50.99));
        System.out.println(ad.add(12, 45, 78.09));
    }
}
