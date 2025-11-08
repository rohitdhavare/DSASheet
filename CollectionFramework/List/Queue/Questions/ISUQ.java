package List.Queue.Questions;

import java.util.LinkedList;
import java.util.Queue;

public class ISUQ
{
    Queue<Integer> q = new LinkedList<>();
    public void push(int val)
    {
        q.add(val);
    }
    public int peek()
    {
        if (q.isEmpty())
        {
            System.out.println("The Queue is Empty");
            return -1;
        }
        else
        {
            for (int i=0;i<q.size()-1;i++)
            {
                q.add(q.remove());
            }
            int x = q.peek();
            q.add(q.remove());
            return x;
        }
    }
    public int pop()
    {
        if (q.isEmpty())
        {
            System.out.println("The Queue is Empty");
            return -1;
        }
        else
        {
            for (int i=0;i<q.size()-1;i++)
            {
                q.add(q.remove());
            }
            int x = q.remove();
            return x;
        }
    }
    public static void main(String[] args) {
        ISUQ stack = new ISUQ();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println(stack.q);

        System.out.println(stack.peek());

        System.out.println(stack.pop());

        System.out.println(stack.q);
    }
}
