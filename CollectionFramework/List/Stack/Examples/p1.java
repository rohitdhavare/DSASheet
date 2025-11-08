package List.Stack.Examples;

import java.util.Stack;

public class p1
{
    public static void addAtBottom(int data,Stack<Integer> st)
    {
        if (st.isEmpty())
        {
            st.push(data);
            return;
        }
        int top = st.pop();
        addAtBottom(data,st);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        addAtBottom(40,st);
        while (!st.isEmpty())
        {
            System.out.println(st.peek());
            st.pop();
        }
    }
}
