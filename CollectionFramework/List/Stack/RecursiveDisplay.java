package List.Stack;

import java.util.Stack;

public class RecursiveDisplay
{
    public static void recursive(int data,Stack<Integer> st)
    {
        if (st.isEmpty())
        {
            return;
        }
        int top = st.pop();
        recursive(data,st);
        System.out.print(top+" ");
        st.push(top);

    }

    public static void reverse(int data,Stack<Integer> st)
    {
        if (st.isEmpty())
        {
            return;
        }
        int top = st.pop();
        System.out.print(top+" ");
        recursive(data,st);

        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        recursive(5,st);

        System.out.println();

        reverse(5,st);


    }
}
