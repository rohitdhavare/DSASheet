package List;

import java.util.LinkedList;

public class Practice
{
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        //list.add(E e);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list);

        //list.add(int index,E element)
        list.add(0,1);

        System.out.println(list);

        LinkedList<Integer> l = new LinkedList<>();
        l.add(10);
        l.add(20);
        l.add(30);

        list.addAll(l);
        System.out.println(list);

        // addFirst()
        list.addFirst(40);
        System.out.println(list);

        //addLast()
        list.addLast(50);
        System.out.println(list);

        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(11);
        l1.add(12);
        l1.add(13);

        System.out.println(l1);

        // clear()
        l1.clear();
        System.out.println(l1);

        // clone()
        l1=(LinkedList)l.clone();
        System.out.println(l1);

        // contains()
        boolean b = l.contains(20);     // return if element 20 are in the list
        System.out.println(b);

        //element()                 // retrive but not a remove first element of the list
        System.out.println(l1.element());

        System.out.println("Get method ");
        // get(int index) :- return specified element from list
        System.out.println(l1.get(1));
        // getFirst()     :- return first element from list
        System.out.println(l1.getFirst());
        // getLast()      :- return last element from list
        System.out.println(l1.getLast());


        // indextOf(Object o)     :- return the position of element if not exist return -1
        System.out.println(l1.indexOf(20));



    }
}
