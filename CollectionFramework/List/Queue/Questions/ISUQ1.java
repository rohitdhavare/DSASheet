package List.Queue.Questions;

import java.util.LinkedList;
import java.util.Queue;

public class ISUQ1
{
    Queue<Integer> q = new LinkedList<>();
    public void push(int x)
    {
        if (q.isEmpty()) q.add(x);
        else {
            q.add(x);
            for (int i=1;i<=q.size()-1;i++)
            {
                q.add(q.remove());
            }
        }

    }
    public int pop()
    {
        return q.remove();
    }
    public int top()
    {
        return q.peek();
    }
    public static void main(String[] args) {
        ISUQ1 st = new ISUQ1();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println(st.q);

        System.out.println(st.top());

        System.out.println(st.pop());

        System.out.println(st.q);
    }
}
