// Parenthesis Checker in java

package List.Stack.Problems;
import java.util.Stack;
public class P1
{
    public static boolean paran(String str,Stack<Character> st)
    {
        for (int i=0;i< str.length();i++)
        {
            char ch = str.charAt(i);
            if (ch=='(' || ch=='[' || ch=='{')
            {
                st.push(ch);
            }
            else {
                if (st.isEmpty()) return false;
                char top = st.peek();
                if (top == '(' && ch == ')' || top == '[' && ch == ']' || top == '{' && ch == '}') {
                    st.pop();
                }
                else {
                    return false;
                }
            }

        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        String str = "({[]})";
        Stack<Character> st = new Stack<>();
        if (paran(str,st)) {
            System.out.println("All the brackets are well-formed.");
        } else {
            System.out.println("The expression is not balanced.");
        }

    }
}
