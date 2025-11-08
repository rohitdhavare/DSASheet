package List.ArrayList;

import java.util.*;

public class CreateALDemo {
    public static void main(String[] args) {
        ArrayList Al = new ArrayList();

        //1.add() method

        Al.add("Rohit");
        Al.add("Rahul");
        Al.add("Shubham");
        Al.add("Harry");

        System.out.println(Al.add(400));

        System.out.println(Al);

        ArrayList Al2 = new ArrayList();

        Al2.add(100);
        Al2.add(200);
        Al2.add(300);

        System.out.println(Al2);

        // 2.addAll() method

        Al.addAll(Al2);
        System.out.println(Al);

        // 3.contains() method
        System.out.println(Al2.contains(599));
        System.out.println(Al2.contains(300));

        // 4.isEmpty()
        System.out.println(Al2.isEmpty());

        //5.size()
        System.out.println(Al2.size());

        System.out.println(Al2);
        // 6.remove() method
        Al2.remove(1);
        System.out.println(Al2);

        //7.get() ......> to retrive the element from set use get() method
        System.out.println(Al2.get(1));

        //8. set() ........> modify the List means add element in exsisting list
        Al2.set(1,400);
        System.out.println(Al2);

        //9.contain()
        System.out.println(Al2.contains(400));
        System.out.println(Al2.contains(500));

        ArrayList al = new ArrayList();
        al.add("Rohit");
        al.add("Mohit");
        al.add("Kohit");
        System.out.println(al.get(0));

        al.set(1,"Rahul");
        System.out.println(al);

        ArrayList a = new ArrayList();
        a.add(2);
        a.add(1);
        a.add(4);
        a.add(3);

        Collections.sort(a);
        System.out.println(a);

    }
}
