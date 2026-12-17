package Array_String;

import java.lang.reflect.Array;
import java.util.*;

public class ArraySortUsingUtilityMethod
{
    static void main() {
        int [] arr={100,70,40,150};

        Arrays.sort(arr);

        for (int ele:arr)
        {
            System.out.print(ele+" ");
        }
    }
}
