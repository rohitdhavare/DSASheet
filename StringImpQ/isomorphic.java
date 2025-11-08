import java.util.HashMap;

public class isomorphic
{
    public static Boolean findisomp(String s1,String s2)
    {
        if (s1.length() !=s2.length())
        {
            return false;
        }
        HashMap<Character,Character> map1= new HashMap<>();
        HashMap<Character,Character> map2= new HashMap<>();

        for (int i=0;i<s1.length();i++)
        {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            if (map1.containsKey(c1))
            {
                if (map1.get(c1)!=c2)
                {
                    return false;
                }

            }
            map1.put(c1,c2);
            System.out.println(c1+" - "+c2);
            if (map2.containsKey(c2) )
            {
                if (map2.get(c2)!=c1)
                {
                    return false;
                }
            }
            map2.put(c2,c1);
        }
        return true;
    }
    public static void main(String[] args) {
        String s1 = "egg";
        String s2 = "ads";

        if (!findisomp(s1,s2))
        {
            System.out.println("No");
        }
        else {
            System.out.println("Yes");
        }
    }
}
