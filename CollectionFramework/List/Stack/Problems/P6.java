package List.Stack.Problems;

import java.util.Stack;

public class P6 {
    public static String reverseword(String str) {
        Stack<String> wordStack = new Stack<>();
        String[] word = str.split(" ");

        int n=0;
        while (n<word.length)
        {
            wordStack.push(word[n]);
            n++;
        }

        StringBuilder sb = new StringBuilder();
        while (!wordStack.isEmpty())
        {
            String reverse = wordStack.pop();
            sb.append(reverse).append(" ");
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        String str = "Rohit Dhavare";
        String reversed = reverseword(str);
        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }
}
