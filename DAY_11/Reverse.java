package DAY_11;

public class Reverse {
    static void rev(int[] num) {
        int start = 0;
        int end = num.length - 1;

        while (start < end) {
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;

            start++;
            end--;
        }

    }

    public static void main(String[] args) {
        int[] start = { 10, 20, 30, 40, 50 };

        System.out.println("Reversed Number: ");
        rev(start);
        for (int i = 0; i <= start.length - 1; i++) {
            System.out.print(start[i] + " ");
        }

    }
}
