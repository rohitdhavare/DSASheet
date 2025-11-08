public class RotationS
{
    public static int rotation(String s1,String s2)
    {
        String temp = s1+s1;
        System.out.println(temp);

        for (int i=0;i<temp.length();i++)
        {
            if (temp.contains(s2))
            {
                return 1;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        String s1 = "aa";
        String s2 = "a";

        int n = rotation(s1,s2);
        if (n==1)
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("false");
        }
    }
}
