package List.Stack.ApanaClg;

import java.util.ArrayList;

public class stackarraylist
{
    static ArrayList<Integer> list = new ArrayList<>();
    public static boolean isEmpty()
    {
        return list.size()==0;
    }
    public static void push(int data)
    {
        list.add(data);
    }
    public static int pop()
    {
        if (isEmpty())
        {
            return -1;
        }
        int top = list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;
    }
    public static int peek()
    {
        if (isEmpty())
        {
            return -1;
        }
        int top = list.get(list.size()-1);
        return top;

    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(40);
        while (!isEmpty())
        {
            System.out.println(peek());
            pop();
        }
    }
}
