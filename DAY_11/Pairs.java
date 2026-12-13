package DAY_11;

public class Pairs {
    static void pair(int[] num) {
        for (int i = 0; i <= num.length - 1; i++) {
            for (int j = i + 1; j <= num.length - 1; j++) {
                System.out.print("(" + num[i] + " , " + num[j] + ")");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] num = { 1, 2, 3, 4, 6 };

        pair(num);
    }
}
