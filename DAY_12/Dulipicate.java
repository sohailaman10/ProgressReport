package DAY_12;

public class Dulipicate {
    static int repeated(int[] num) {
        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                if (num[i] == num[j]) {
                    return num[i];
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] num = { 1, 2, 4, 3, 4 };
        System.out.println(repeated(num));
    }
}
