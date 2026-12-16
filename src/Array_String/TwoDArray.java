package Array_String;

import java.util.Scanner;

public class TwoDArray
{
    static void main(String[] args) {
        //here we make the 2D array..!

        int[][] arr=new int[3][4];

        System.out.println("APP IS START");
        Scanner sc = new Scanner(System.in);
        //takes an INP
        for (int i=0;i<arr.length;i++)
        {
            for (int j=0;j<arr[i].length;j++)
            {
                System.out.print("Enter Your Detials :  ");
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }

        //for run that output
        for (int i=0;i<arr.length;i++)
        {
            for (int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
