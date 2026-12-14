package LAB2;

import java.util.Scanner;

public class p5 {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scannerObj.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scannerObj.nextInt();
        }

        boolean[] visited = new boolean[n];

        System.out.println("Occurrences:");
        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println("Occurrence of " + arr[i] + "=" + count);
        }
    }
}
