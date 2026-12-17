package DAY_12;

public class SumOfArray {
    static int sum(int[] num) {
        int result = 0;

        for (int i = 0; i < num.length; i++) {
            result = num[i] + result;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] num = { 1, 2, 3, 4, 5 };
        System.out.println("Sum of the Array: " + sum(num));
    }
}
