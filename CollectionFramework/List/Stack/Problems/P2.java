//Reverse a String using a stack

package List.Stack.Problems;

import java.util.Stack;

public class P2
{
    public static void main(String[] args) {
        String str = "Rohit";
        Stack<Character> st = new Stack<>();

        for (int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            st.push(ch);
        }
        int sz = st.size();
        for (int i=0;i<sz;i++)
        {
            char cn = st.pop();
            System.out.print(cn);
        }


    }
}
