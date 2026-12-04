package DAY_4;

public class Pattern13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int space = 1; space <= i; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 5 - i + 1; star++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
