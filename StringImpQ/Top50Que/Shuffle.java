package Top50Que;
public class Shuffle
{
    static boolean isvalidshuffle(String s1, String s2,String s3)
    {
        int i=0;
        int j=0;
        int len1 = s1.length();
        int len2 = s2.length();

        if (s3.length()!= len1+len2)return false;

        for (int k=0;k<s3.length();k++)
        {
            char ch = s3.charAt(k);
            if (i<len1 && ch==s1.charAt(i))
            {
                i++;
            } else if (j<len2 && ch==s2.charAt(j))
            {
                j++;
            }else {
                return false;
            }
        }
        return(i==s1.length() && j==s2.length());
    }
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "dec";
        String s3 = "adbcec";

        if (!isvalidshuffle(s1,s2,s3))
        {
            System.out.println("IT is not valid shuffle");
        }
        else {
            System.out.println("IT is valid shuffle");
        }
    }
}
