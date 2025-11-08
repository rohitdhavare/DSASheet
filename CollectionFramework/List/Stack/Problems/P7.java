package List.Stack.Problems;
import java.util.Stack;
public class P7
{
    public static void main(String[] args) {
        String str = "Rohit Dhavare";
        String s = reversesentence(str);
        System.out.println("Old : "+str);
        System.out.println();
        System.out.println("New : "+s);
    }

    private static String reversesentence(String str)
    {
        Stack<Character> st = new Stack<>();
        String result = "";
        for (char ch:str.toCharArray())
        {
            if (ch!=' ')
            {
                st.push(ch);
            }
            else
            {
                while (!st.isEmpty())
                {
                    result+=st.pop();
                }
                result+=' ';
            }
        }
        while (!st.isEmpty())
        {
            result+=st.pop();
        }
        return result;
    }
}