package DAY_14;

import java.util.Scanner;

public class TWOdemission {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][5];

        System.out.println("Enter the number in Array: ");
        for (int i = 0; i <= a.length - 1; i++) {
            for (int j = 0; j <= a[i].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Array Element s are: ");
        for (int i = 0; i <= a.length; i++) {
            for (int j = 0; j <= a[i].length; j++) {
                System.out.print(a[i][j] + " ");
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
            System.out.println();
        }
        sc.close();
    }
}
