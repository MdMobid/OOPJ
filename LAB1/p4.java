package LAB1;
import java.util.Scanner;

public class p4 {
    
    public static void main(String[] arg){

        int no;
        int r, sum = 0, temp;
        Scanner scannerObject = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        no = scannerObject.nextInt();
        temp = no;

        while(no > 0){
            r = no % 10;
            sum = (sum * 10) + r;
            no = no / 10;
        }

        if (temp == sum){
            System.out.println("Number is a Pallindrome");
        } else {
            System.out.println("Number is not a Pallindrome");
        }
    }
}
