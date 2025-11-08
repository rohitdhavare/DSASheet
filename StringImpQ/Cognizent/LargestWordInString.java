package Cognizent;

public class LargestWordInString
{
    public static void largest(String str)
    {
        String lg = "";
        String sm = "";
        String word = "";
        for (int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if (ch!=' ')
            {
                word+=ch;
            }
            else {
                if (!word.isEmpty()) {
                    if (lg.isEmpty() || word.length() > lg.length()) {
                        lg = word;
                    }
                    if (sm.isEmpty() || word.length() < sm.length()) {
                        sm = word;
                    }
                    word = "";
                }
            }
        }
        if (!word.isEmpty()) {
            if (word.length() > lg.length()) {
                lg = word;
            }
            if (word.length() < sm.length()) {
                sm = word;
            }
        }
        System.out.println("Largest : "+lg);
        System.out.println("Smallest : "+sm);
    }
    public static void main(String[] args) {
        String str = "The Super Star";
        largest(str);
    }
}
