package List.LinkedList;

import javax.sound.sampled.Line;
import java.util.LinkedList;

public class CreateLinkedListDemo
{
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList<>();

        l1.add(10);
        l1.add(20);
        l1.add(30);

        System.out.println(l1);

        l1.addFirst(5);
        l1.addLast(50);

        System.out.println(l1);

        System.out.println(l1.getFirst());

        l1.removeFirst();
        System.out.println(l1);

        for (Object i: l1)
        {
            System.out.println(i);
        }


    }
}
