package BasicCommonQues;
import java.util.Stack;

public class P1 {
    public static void findsol(Stack<Integer> stack,int count,int pos)
    {
        if(stack.isEmpty())return;
        int top = stack.pop();
        if(count!=pos)
        {
            findsol(stack,count+1,pos);
            stack.push(top);
        }

    }
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        int count = 1;
        int pos = 3;
        findsol(stack,count,pos);
        System.out.println(stack);
    }
}

