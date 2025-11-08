package List.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class DisplayQueue
{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> r = new LinkedList<>();

        q.add(10);q.add(20);q.add(30);

        while (q.size()>0)
        {
            System.out.print(q.peek()+" ");
            r.add(q.poll());
        }
        System.out.println(r);
    }
}
