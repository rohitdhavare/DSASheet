package Top50Que;
public class P1
{
    static char duplchar(String s)
    {
        for (int i=0;i<s.length();i++)
        {
            for (int j=i+1;j<s.length();j++)
            {
                if (s.charAt(i)==s.charAt(j))
                {
                    return s.charAt(i);
                }
            }
        }
        return 'N';
    }
    public static void main(String[] args) {
        String s = "this test is the final";

        System.out.println(duplchar(s));
    }
}