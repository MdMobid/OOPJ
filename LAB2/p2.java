package LAB2;
import java.util.Scanner;

public class p2 {

    private final int n = 10;
    private int arr[];

    public void input(){
        arr = new int[n];
        Scanner scannerObj = new Scanner(System.in);

        for (int i = 0; i < n; i++){
            System.out.print("Enter No." + (i+1) + ": ");
            arr[i] = scannerObj.nextInt();
        }
    }

    public void calOddEven(){
        int even = 0;
        int odd = 0;

        for (int i = 0; i < n; i++){
            if (arr[i]%2 == 0){
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("No of Even Numbers: " + even);
        System.out.println("No of Odd Numbers: " + odd);
    }

    public static void main(String[] args){ 
      p2 oe = new p2();
      oe.input();
      oe.calOddEven();
    }
}