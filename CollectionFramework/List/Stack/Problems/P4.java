//Reverse an array using Stack

package List.Stack.Problems;

import java.util.Stack;

public class P4
{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        Stack<Integer> st = new Stack<>();
        for (int i=0;i<arr.length;i++)
        {
            st.push(arr[i]);
        }
        int sz = st.size();
        for (int i=0;i<sz;i++)
        {
            int n = st.pop();
            System.out.print(n);
        }
    }
}
