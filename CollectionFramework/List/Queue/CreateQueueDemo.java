package List.Queue;

import java.util.*;

public class CreateQueueDemo
{
    public static void main(String[] args) {
        // To create Queue in java by different ways linke LinkedList , PriorityQueue, ArrayDeque

        //1. Create Queue by using LinkedList
        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(4);
        q.add(3);
        q.offer(5);

        System.out.println(q);

        q.remove();

        System.out.println(q);

        q.poll();
        System.out.println(q);

        System.out.println(q.peek());
        System.out.println(q.element());

        System.out.println(q.size());


        Queue<Integer> pq = new PriorityQueue<>();

        pq.offer(10);
        pq.offer(20);
        pq.offer(30);
        pq.offer(50);
        pq.offer(40);

        System.out.println(pq);


        Queue<Integer> adq = new ArrayDeque<>();

        adq.add(20);
        adq.add(10);
        adq.add(30);

        System.out.println(adq);


    }
}