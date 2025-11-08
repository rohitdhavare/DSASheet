//Delete Middle element from stack

package List.Stack.Problems;

import java.util.Stack;

public class P5
{
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(12);
        st.push(30);
        st.push(40);

        System.out.println(st);
        int n = st.size();
        int del = n/2;

        Stack<Integer> rt = new Stack<>();
        for (int i=0;i<del;i++)
        {
            rt.push(st.pop());
        }
        st.pop();
        for (int i=0;i<rt.size()+1;i++)
        {
            st.push(rt.pop());
        }

        System.out.println(st);
        System.out.println(rt);
    }
}
