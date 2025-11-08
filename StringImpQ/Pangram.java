public class Pangram
{
    static final int max = 26;
    public static boolean pangrams(String s)
    {
        boolean[] vs = new boolean[max];
        for (int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if (ch>='a'&&ch<='z')
            {
                vs[ch-'a']=true;
            } else if (ch>='A'&&ch<='Z')
            {
                vs[ch-'A']=true;
            }
        }
        for (int i=0;i<max;i++)
        {
            if (!vs[i])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog";
        System.out.println(pangrams(str));
    }
}