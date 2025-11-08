package Top50Que;


public class RepeatedWord
{
    public static String repeteadwd(String str)
    {
        String[] words = str.split("\\s+");

        for (int i=0;i<words.length;i++)
        {
            for (int j=i+1;j<words.length;j++)
            {
                if (words[i].equals(words[j]))
                {
                    return words[i];
                }
            }
        }
        return "No repeted word found";
    }
    public static void main(String[] args) {
        String str="this test is the final test";

        System.out.println(repeteadwd(str));
    }
}
