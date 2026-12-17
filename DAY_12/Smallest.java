package DAY_12;

public class Smallest {
    static int small(int[] arr) {
        int res = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (res > arr[i]) {
                res = arr[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 1, 5 };
        System.out.println(small(arr));
    }
}
