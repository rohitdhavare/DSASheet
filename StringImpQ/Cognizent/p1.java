package Cognizent;
public class p1
{
    public static int sum(String str)
    {
        String temp = "0";
        int s = 0;
        for (int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if (Character.isDigit(ch))
            {
                temp+=ch;
            }
            else {
                s+=Integer.parseInt(temp);
                temp="0";
            }
        }
        return  s+=Integer.parseInt(temp);
    }

    public static void main(String[] args) {
        String str = "1abc23";
        System.out.println("The sum is : "+sum(str));
    }
}