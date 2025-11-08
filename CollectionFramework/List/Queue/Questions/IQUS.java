// Implement Queue using Stack
// Push efficient
package List.Queue.Questions;

import java.util.Stack;

public class IQUS
{
    Stack<Integer> st = new Stack<>();
    Stack<Integer> rt = new Stack<>();


    public void Push(int x)
    {
        st.push(x);
    }
    public int Pop()
    {
        if (st.isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        else
        {
            while (st.size()>1)
            {
                rt.push(st.pop());
            }
            int n = st.pop();
            while (!rt.isEmpty())
            {
                st.push(rt.pop());
            }
            return n;
        }
    }

    public int Peek()
    {
        if (st.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        else
        {
            while (st.size()>1)
            {
                rt.push(st.pop());
            }

            int n = st.peek();

            while (!rt.isEmpty())
            {
                st.push(rt.pop());
            }
            return n;
        }
    }
    public static void main(String[] args) {
        IQUS s = new IQUS();
        s.Push(10);
        s.Push(20);
        s.Push(30);
        s.Push(40);
        s.Push(50);

        System.out.println(s.st);

        System.out.println(s.Peek());

        System.out.println(s.Pop());
        System.out.println(s.st);
    }
}
