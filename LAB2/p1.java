package LAB2;
import java.util.Scanner;

public class p1{

    public static void main(String[] agrs){

        int num1, num2, num3;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 Number: ");
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        num3 = sc.nextInt();

        if(num1 >= num2 && num1 >= num3){
            System.out.println(num1);
        } else if (num2 >= num1 && num2 >= num3){
            System.out.println(num2);
        } else {
            System.out.println(num3);
        }
    }

}