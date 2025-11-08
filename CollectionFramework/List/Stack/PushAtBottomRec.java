package List.Stack;

import java.util.Stack;

public class PushAtBottomRec {
    public static void PushAtBtmRec(int data, Stack<Integer> st) {
        if (st.isEmpty()) {  // Base case: If stack is empty, push element at bottom
            st.push(data);
            return;  // Stop recursion
        }

        int top = st.pop();  // Remove top element
        PushAtBtmRec(data, st); // Recursive call with remaining stack
        st.push(top);  // Push the removed element back
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        PushAtBtmRec(5, st);

        System.out.println(st);
    }
}
