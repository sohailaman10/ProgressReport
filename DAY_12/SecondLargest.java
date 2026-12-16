package DAY_12;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (largest < arr[i]) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] > second && arr[i] != largest) {
                second = arr[i];
            }
        }
        System.out.println(largest);
        System.out.println(second);
    }
}