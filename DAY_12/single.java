package DAY_12;

public class single {
    // static int snglenum(int[] num) {
    // int count = 0;
    // for (int i = 0; i < num.length; i++) {
    // for (int j = 0; j < num.length; j++) {
    // if (num[i] == num[j]) {
    // count++;
    // }
    // }
    // }
    // if (count == 1) {
    // return num[i];
    // }
    // return -1;
    // }

    static int snglenum(int[] num) {

        for (int i = 0; i < num.length; i++) {

            int count = 0;

            for (int j = 0; j < num.length; j++) {

                if (num[i] == num[j]) {
                    count++;
                }
            }

            if (count == 1) {
                return num[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] num = { 1, 2, 2, 3, 3 };
        System.out.println(snglenum(num));
    }
}
