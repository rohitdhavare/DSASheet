package Cognizent;

public class RemoveCharFString
{
//    public static String Removech(String s1,String s2)
//    {
//        String result = "";
//        for (int i=0;i<s1.length();i++)
//        {
//            char ch = s1.charAt(i);
//            if (s2.indexOf(ch)==-1)  // main logic
//            {
//                result=result + ch;
//            }
//        }
//        return result;
//    }
    public static String Removech(String s1,String s2)
    {
        char ch = s2.charAt(0);
        String result = "";
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)!=ch)
            {
                result+=s1.charAt(i);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String s1 = "geeksforgeeks";
        String s2 = "k";

        System.out.println(Removech(s1,s2));
    }
}