public class ReverseS
{
    public static void main(String[] args) {
        /// way 1

        StringBuffer sb = new StringBuffer("Rohit");
        System.out.println(sb.reverse());

        // way 2

        String s = "Dhavare";
        for (int i=s.length()-1;i>=0;i--)
        {
            char ch = s.charAt(i);
            System.out.println(ch);
        }


    }
}
