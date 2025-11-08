package Cognizent;

import java.util.Scanner;

public class BinaryPatternCheck
{
    public static boolean isBinary(String binary)
    {
        if (binary.isEmpty() && binary==null)
        {
            return false;
        }

        for (int i=0;i<binary.length();i++)
        {
            char ch = binary.charAt(i);
            if (ch!='0' && ch!='1')
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the binary number : ");
        String binary = sc.nextLine();
        System.out.println(isBinary(binary));
    }

}