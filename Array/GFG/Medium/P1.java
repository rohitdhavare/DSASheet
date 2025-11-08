package GFG.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P1
{
    public static List<List<Integer>> findsoln(int[] arr)
    {
        Arrays.sort(arr);
        List<List<Integer>> result = new ArrayList<>();

        for (int i=0;i<arr.length-2;i++)
        {
            if(i>0&&arr[i]==arr[i-1])continue;
            int left = i+1;
            int right = arr.length-1;

            while(left<right)
            {
                int sum = arr[i]+arr[left]+arr[right];
                if (sum==0)
                {
                    result.add(Arrays.asList(arr[i],arr[left],arr[right]));
                    while(left<right && arr[left]==arr[left+1])left++;
                    while(left<right && arr[right]==arr[right-1])right--;

                    left++;
                    right--;
                }else if(sum<0)
                {
                    left++;
                } else if (sum>0) {
                    right--;
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {-1,-1,1,-2,3,4,0,6};
        List<List<Integer>> list = findsoln(arr);
        System.out.println(list);
    }
}