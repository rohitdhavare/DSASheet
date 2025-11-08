public class MinDis
{
    static int closeDis(String[] str,String word1,String word2)
    {
        int index1=-1;
        int index2 = -1;
        int mind = Integer.MAX_VALUE;
        for (int i=0;i<str.length;i++)
        {
            if (str[i].equals(word1))
            {
                index1=i;
            }
            if (str[i].equals(word2))
            {
                index2=i;
            }
            if (index1 != -1 && index2 != -1)
            {
                mind=Math.min(mind,Math.abs(index1-index2));
            }
        }
        if (mind == Integer.MAX_VALUE) {
            return -1; // One or both words not found
        } else {
            return mind; // Valid minimum distance found
        }
    }
    public static void main(String[] args) {
        String[] str = { "the", "quick", "brown", "fox", "take"};
        String word1 = "quick";
        String word2 = "take";

        System.out.println(closeDis(str,word1,word2));
    }
}
