package List.Queue.Questions;

import java.util.Stack;

public class P1 {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> rt = new Stack<>();

    public void Push(int x) {
        st.push(x);
    }

    public int Pop() {
        if (st.isEmpty()) {
            System.out.println("The Queue is Empty");
            return -1;
        } else {
            while (st.size() > 1) {
                rt.push(st.pop());
            }
            int n = st.pop();
            while (!rt.isEmpty()) {
                st.push(rt.pop());
            }
            return n;
        }
    }

    public int Peek() {
        if (st.isEmpty()) {
            System.out.println("The Queue is Empty");
            return -1;
        } else {
            while (st.size() > 1) {
                rt.push(st.pop());
            }
            int n = st.peek();
            while (!rt.isEmpty()) {
                st.push(rt.pop());
            }
            return n;
        }
    }

    public static void main(String[] args) {
        P1 p = new P1();
        p.Push(7);
        p.Push(14);
        p.Push(45);
        p.Push(67);
        p.Push(97);

        System.out.println(p.st);

        System.out.println(p.Peek());
        p.Pop();
        System.out.println(p.st);
    }

}