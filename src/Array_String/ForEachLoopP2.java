package Array_String;

public class ForEachLoopP2
{
    static void main() {
        //here we are going to move the array next part

        int[][] arr={{2,3,4},{5,6,7,8}};//jagged array right

        for (int row[]:arr)
        {
            for (int ele:row)
            {
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
