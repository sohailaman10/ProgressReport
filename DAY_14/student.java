package DAY_14;

import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][5];
        String[] name = new String[3];

        System.out.println("Enter the number in Array: ");
        System.out.println("ENter the number of the prime");
        for (int i = 0; i <= a.length - 1; i++) {
            name[i] = sc.nextLine();
            for (int j = 0; j <= a[i].length - 1; j++) {
                a[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }

        System.out.println("Array Element s are: ");
        for (int i = 0; i <= a.length - 1; i++) {
            System.out.print(name[i] + ": ");
            for (int j = 0; j <= a[i].length - 1; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
