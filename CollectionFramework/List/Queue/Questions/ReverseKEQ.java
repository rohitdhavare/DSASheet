// Reverese K Element in Queue

package List.Queue.Questions;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseKEQ 
{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        
        int k = 4;
        System.out.println(q);
        
        reverseQ(q,k);

        System.out.println(q);
    }

    private static void reverseQ(Queue<Integer> q, int k)
    {
        Stack<Integer> st = new Stack<>();

        for (int i=0;i<k;i++)
        {
            st.push(q.remove());
        }
        while (!st.isEmpty())
        {
            q.add(st.pop());
        }
        int n = q.size()-k;

        for (int i=0;i<n;i++)
        {
            q.add(q.remove());
        }
    }
}