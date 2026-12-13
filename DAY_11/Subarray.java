package DAY_11;

public class Subarray {
    static void sub(int[] num) {
        for (int i = 0; i <= num.length - 1; i++) {
            int start = i;
            for (int j = i; j <= num.length - 1; j++) {
                int end = j;
                for (int k = start; k <= end; k++) {
                    System.out.print("(" + num[k] + " " + ")");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] number = { 2, 4, 6, 8, 10 };
        sub(number);
    }
}
