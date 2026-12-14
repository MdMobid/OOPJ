package LAB2;
import java.util.Scanner;

public class p6{

    private final int size = 3;
    private int arr[][];

    public void input(){
        arr = new int[size][size];
        Scanner scannerObj = new Scanner(System.in);

        for (int i = 0; i < size; i++){
            for (int j = 0; j < size; j++){
                System.out.print("Enter [" + i + "][" + j+"]: ");
                arr[i][j] = scannerObj.nextInt();
            }
        }
    }

    public void sum(){
      int left = 0;
      int right = 0;

      for (int i = 0; i < size; i++){
        for (int j = 0; j < size; j++){
        if (i == j)
            left += arr[i][j];
        }
      }

      for (int i = 0; i < size; i++){
        for (int j = 0; j < size; j++){
        if (i+j == (size-1))
            right += arr[i][j];
        }
      }

      String newline = System.getProperty("line.separator");
      System.out.println(newline + "Left Sum: " + left);
      System.out.println(newline + "Right Sum: " + right);
    }

    public static void main(String[] args){
      p6 lrs = new p6();
      lrs.input();
      lrs.sum();
    }
}