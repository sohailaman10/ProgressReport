package Day_2;
import java.util.Scanner;

public class Nameee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is : " + age);
        System.out.println("Enter your name : ");
        String name = sc.nextLine(); 
        System.out.println("Your name is : " + name);
        sc.nextLine();
        System.out.println("Enter your height is : ");
        float height = sc.nextFloat();
        System.out.println("Your height is : " + height);
    }
}
