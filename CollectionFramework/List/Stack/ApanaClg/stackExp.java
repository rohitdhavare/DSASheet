// Create stack using Array

package List.Stack.ApanaClg;

public class stackExp
{
    private int mazsize;
    private int[] stackarray;
    private int top;
    public stackExp(int size)
    {
        mazsize=size;
        stackarray=new int[mazsize];
        top=-1;
    }
    public void push(int value)
    {
        if (top==mazsize-1)
        {
            System.out.println("Stack overflow");
            return;
        }
        stackarray[++top]=value;
        System.out.println(value+" pushed in stack");
    }
    public int pop()
    {
        if (top==-1)
        {
            System.out.println("Stack underflow");
            return -1;
        }
        int popElement = stackarray[top--];
        System.out.println(popElement+" Element poped");
        return popElement;
    }
    public int peek()
    {
        if (top==-1)
        {
            System.out.println("Stack empty");
            return -1;
        }
        return stackarray[top];
    }
    public boolean isEmpty()
    {
        return (top==-1);
    }

    public static void main(String[] args) {
        stackExp s = new stackExp(2);

        System.out.println(s.isEmpty());

        s.pop();

        s.push(10);
        s.push(20);
        s.push(20);

        System.out.println(s.peek());

        s.pop();

        System.out.println(s.isEmpty());
    }
}
