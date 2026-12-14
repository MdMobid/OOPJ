package LAB1;

import java.util.Scanner;

public class p5 {

    public static void main(String[] args) {
        String firstName;
        String lastName;

        Scanner scannerObject = new Scanner(System.in);

        System.out.print("Enter first name: ");
        firstName = scannerObject.next();
        System.out.print("Enter second name: ");
        lastName = scannerObject.next();

        System.out.println(lastName + " " + firstName);
    }
}
