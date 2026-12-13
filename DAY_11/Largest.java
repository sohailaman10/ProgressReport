package DAY_11;

import java.util.*;

public class Largest {
    static int larger(int[] number) {
        int Maxnumber = Integer.MIN_VALUE;
        for (int i = 0; i < number.length; i++) {
            if (Maxnumber < number[i]) {
                Maxnumber = number[i];
            }
        }
        return Maxnumber;
    }

    public static void main(String[] args) {
        int[] number = { 10, 20, 30, 40, 23, 21 };
        int max = larger(number);
        System.out.println("Largest number: " + max);
    }
}
