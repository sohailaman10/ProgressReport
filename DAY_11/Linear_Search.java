package DAY_11;

public class Linear_Search {
    static int linear(int[] nnumber, int key) {
        for (int i = 0; i <= nnumber.length; i++) {
            if (nnumber[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] number = { 1, 2, 3, 4, 2, 1, 31, 1 };
        int key = 31;

        int index = linear(number, key);
        if (index == -1) {
            System.out.println("Not Found!");
        } else {
            System.out.println("Element found in index: " + index);
        }
    }
}
