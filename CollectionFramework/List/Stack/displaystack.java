// Display stack element without lossing the data & without println stmt

package List.Stack;

import java.util.Stack;

public class displaystack
{
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(40);
        st.push(50);

        //System.out.println(st);

//        Stack<Integer> t = new Stack<>();
//        while (st.size()>0)
//        {
//            t.push(st.pop());
//        }
//        while (t.size()>0)
//        {
//            int x = t.pop();
//            System.out.print(x+" ");
//            st.push(x);
//        }System.out.println();


        // Using arrays to print stack element

//        int n = st.size();
//        int[] arr = new int[n];
//
//        for (int i=n-1;i>=0;i--)
//        {
//            arr[i]= st.pop();
//        }
//        for (int i=0;i<n;i++)
//        {
//            System.out.print(arr[i]+" ");
//            st.push(arr[i]);
//        }
//        System.out.println(st);

        // Recursive way to print element of stack
        System.out.println("Display Recursively : ");


    }
}
