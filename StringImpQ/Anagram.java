import java.util.Arrays;

public class Anagram
{
    static boolean anagramS(String s1,String s2)
    {
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();

        if (s1.length()!=s2.length())
        {
            return false;
        }

        Arrays.sort(c1);
        Arrays.sort(c2);

        for (int i=0;i<c1.length;i++)
        {
            if (c1[i]!=c2[i])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String s1 = "LISTEN";
        String s2 = "SILENT";

        System.out.println(anagramS(s1,s2));
    }
}
