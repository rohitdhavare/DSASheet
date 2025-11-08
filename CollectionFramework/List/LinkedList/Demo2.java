package List.LinkedList;

import java.util.LinkedList;

public class Demo2
{
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();

        list.addFirst("is");
        list.addFirst("this");
        list.addLast("list");

        System.out.println(list);
    }
}
