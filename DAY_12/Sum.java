package DAY_12;

import java.util.*;

public class Sum {
    static void sum(int[] number) {

        int max_sum = Integer.MIN_VALUE;
        int curr_sum = 0;

        for (int i = 0; i < number.length; i++) {

            int st = i;

            for (int j = i; j < number.length; j++) {

                int end = j;
                curr_sum = 0;

                for (int k = st; k <= end; k++) {

                    curr_sum = curr_sum + number[k];

                }

                if (max_sum < curr_sum) {
                    max_sum = curr_sum;
                }

                System.out.println(curr_sum);
            }
        }

        System.out.println("Maximum Subarray Sum: " + max_sum);
    }

    public static void main(String[] args) {

        int[] num = { 2, 4, 6, 8, 10 };

        sum(num);
    }
}
