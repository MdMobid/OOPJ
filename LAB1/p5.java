package LAB1;

import java.util.Scanner;

public class p5 {

    public static void main(String[] args) {
        String firstName;
        String lastName;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        firstName = sc.next();
        System.out.print("Enter second name: ");
        lastName = sc.next();

        System.out.println(lastName + " " + firstName);
    }
}
