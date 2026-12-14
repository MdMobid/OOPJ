package LAB1;
import java.util.Scanner;

public class p2 {
    
    public static void main(String[] args){
        int marks;

        Scanner scannerObject = new Scanner(System.in);

        System.out.print("Enter Student Marks: ");
        marks = scannerObject.nextInt();

        if (marks >= 90){
            System.out.println("O");
        } else if ( marks >= 80){
            System.out.println("E");
        } else if ( marks >= 70){
            System.out.println("A");
        } else if ( marks >= 60){
            System.out.println("B");
        } else if ( marks >= 50){
            System.out.println("C");
        } else if ( marks >= 40){
            System.out.println("D");
        }  else {
            System.out.println("F");
        }
    }
}
