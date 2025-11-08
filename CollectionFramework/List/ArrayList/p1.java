package List.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class p1
{
    public static void main(String[] args) {
        ArrayList a = new ArrayList();

        Scanner sc = new Scanner(System.in);

        for (int i=0;i<5;i++)
        {
            int n = sc.nextInt();
            a.add(n);
        }

        System.out.println(a);

        System.out.println(a.get(2));

        a.add(2,4);

        System.out.println(a);

        System.out.println(a.set(2,3));

        System.out.println(a);

        a.remove(3);
        System.out.println(a);

        int n = a.size();

        System.out.println(n);

        for (int i = 0;i<a.size();i++)
        {
            System.out.print(" "+a.get(i));
        }
    }
}
