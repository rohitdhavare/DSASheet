package Cognizent;

public class ReverseString
{
    public static void main(String[] args) {

        // Way 1
        String str = "Rohit Dhavare";
        StringBuilder sb = new StringBuilder(str);

        sb.reverse();

        System.out.println(sb);


        // way 2
        String s = "Ashokrao Mane";
        for (int i=s.length()-1;i>=0;i--)
        {
            System.out.print(s.charAt(i));
        }
    }
}
