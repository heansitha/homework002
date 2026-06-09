package co.istad.homework;

import java.util.Scanner;

public class ClassWork002 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("=> Enter number of sub-arrays: ");
            int n = sc.nextInt();

            int[][] arr = new int[n][];
            int sum = 0;
            for (int i = 0; i < n; i++) {
                System.out.print("\n=> Enter the size for sub-array [" + i + "]: ");
                int size = sc.nextInt();
                arr[i] = new int[size];
                for (int j = 0; j < size; j++) {
                    System.out.print(" -> Enter value for [" + i + "][" + j + "]: ");
                    arr[i][j] = sc.nextInt();
                    sum += arr[i][j];
                }
                System.out.println("----------------------------------");
            }
            System.out.println("\n============= [[ Your Arrays ]] =============");

            for (int i = 0; i < arr.length; i++) {
                System.out.print("-> Sub-array(" + (i + 1) + "): ");

                for (int j = 0; j < arr[i].length; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("-> Sum of every element : " + sum);
        }


}
