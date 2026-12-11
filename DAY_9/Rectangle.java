package DAY_9;

class Rect {
    int display(int length, int breadht) {
        return length * breadht;
    }
}

public class Rectangle {
    public static void main(String[] args) {
        int length = 12;
        int breadht = 12;
        Rect r = new Rect();
        System.out.println("Area of rectangle : " + r.display(length, breadht));
    }

}
