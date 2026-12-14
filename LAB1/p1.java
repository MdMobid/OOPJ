package LAB1;
import java.util.Scanner;

public class p1 {

    public static void main(String[] args){
        String name;
        int roll;
        String section;
        String branch;

        Scanner scannerObject = new Scanner(System.in);

        System.out.print("Enter Name, Roll No, Section, Branch: ");
        name = scannerObject.next();
        roll = scannerObject.nextInt();
        section = scannerObject.next();
        branch = scannerObject.next();

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Section: " + section);
        System.out.println("Branch: " + branch);
    }
}
