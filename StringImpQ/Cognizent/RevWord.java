package Cognizent;

import java.util.Stack;

//Reverse words in a string
public class RevWord
{
    static String reverseword(String str)
    {
        StringBuilder word = new StringBuilder();
        Stack<String> stack = new Stack<>();
        for (int i=0;i<str.length();i++)
        {
            if (str.charAt(i)!=' ')
            {
                word.append(str.charAt(i));
            }
            else if (word.length()>0)
            {
                stack.push(word.toString());
                word.setLength(0);
            }
        }
        if (word.length()>0)
        {
            stack.push(word.toString());
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty())
        {
            result.append(stack.pop());
            if (!stack.isEmpty())
            {
                result.append(" ");
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "Rohit Dilip Dhavare";
        System.out.println("Old String : "+str);
        System.out.println("New String : "+reverseword(str));
    }
}
