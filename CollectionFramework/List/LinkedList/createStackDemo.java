package List.LinkedList;

import java.util.Stack;

public class createStackDemo
{
    public static void Stackdemo()
    {
        Stack<String> st = new Stack<>();
        st.push("kolhapur");
        st.push("Solapur");
        st.push("Mumbai");

        System.out.println(st);

        System.out.println(st.peek());

        System.out.println(st);

        System.out.println(st.pop());

        System.out.println(st);

        System.out.println(st.size());

        System.out.println(st.isEmpty());

        System.out.println();
    }
    public static void main(String[] args)
    {
        Stackdemo();
    }
}
