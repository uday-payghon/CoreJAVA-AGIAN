package Array_String;

import java.util.Scanner;

public class oneDArray
{
    //arraay is an index based homegenous array .which holds the similar
    // data type to
    // positive integeer they will allowad you
    static void main() {
        int[] arr=new int[3];
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;

        //this is an manual we have be set right //
        //java is secure and roubust bcz he will not allow you to the buffer over problem
        //so for this case we are not going outside of the java code directly thats the thing is.

        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+"  ");
        }
        //but now we have to take input form the user and then we have to be print out it tell me how you can..??

        int[] ArrInp=new int[5];
        ArrInp= TakesInputArr(ArrInp);

        //Runt the array again
        for(int i=0;i<ArrInp.length;i++)
        {
            System.out.print(ArrInp[i]+"  ");
        }
    }
    static int[] TakesInputArr(int[] Arr)
    {
        Scanner scanner = new Scanner(System.in);
        for (int i=0;i<Arr.length;i++)
        {
            System.out.print("Enter the Arr"+Arr[i]+"Data you want to be add");
            Arr[i]=scanner.nextInt();
        }
        return Arr;
    }
}
