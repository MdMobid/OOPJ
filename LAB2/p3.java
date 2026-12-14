package LAB2;

import java.util.Scanner;

public class p3 {

    private int n;
    private int arr[];

    public void input() {
        Scanner scannerObj = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        n = scannerObj.nextInt();
        arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter No. " + (i + 1) + ": ");
            arr[i] = scannerObj.nextInt();
        }
    }

    public void sort() {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        p3 obj = new p3();
        obj.input();
        obj.sort();
    }
}