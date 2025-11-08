package Cognizent;

public class RemoveDupChar
{
    public static String duplicate(String str)
    {
        String result = "";
        for (int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(result.indexOf(ch)==-1)
            {
                result+=ch;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String str = "geeksforgeeks";
        System.out.println(duplicate(str));
    }
}
