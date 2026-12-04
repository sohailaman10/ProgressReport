package DAY_4;

public class Pattern14 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int space = 1; space <= 5 - i + 1; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= i; star++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
