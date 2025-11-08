package Cognizent;
// Calculate sum of all numbers present in a string
// Input:  1abc23
// Output: 24
// Explanation: 1 + 23 = 24

public class SumNumbersInString
{
    public static int sum(String str)
    {
        String temp="0";
        int s = 0;
        for (int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if (Character.isDigit(ch))
            {
                temp+=ch;
            }
            else
            {
                s+=Integer.parseInt(temp);
                temp="0";
            }
        }
        return s+=Integer.parseInt(temp);   // It complete last iterartion
    }
    public static void main(String[] args) {
        String str = "1abc23";
        System.out.println(sum(str));
    }
}
