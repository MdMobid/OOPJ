package LAB1;
import java.util.Scanner;

public class p1 {

    public static void main(String[] args){
        String name;
        int roll;
        String section;
        String branch;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name, Roll No, Section, Branch: ");
        name = sc.next();
        roll = sc.nextInt();
        section = sc.next();
        branch = sc.next();

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Section: " + section);
        System.out.println("Branch: " + branch);
    }
}
