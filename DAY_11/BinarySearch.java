package DAY_11;

public class BinarySearch {

    static int bin(int[] number, int key) {
        int start = 0;
        int end = number.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (number[mid] == key) {
                return mid;
            }

            if (number[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] number = { 2, 4, 5, 6, 7, 8, 2 };
        int key = 2;

        int index = bin(number, key);

        if (index == -1) {
            System.out.println("Not Found");
        } else {
            System.out.println("Index found on: " + index);
        }

    }
}
