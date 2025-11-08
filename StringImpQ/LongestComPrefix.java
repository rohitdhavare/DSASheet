import java.util.Arrays;

public class LongestComPrefix
{
    public static String LonComPref(String[] arr)
    {
        String first = arr[0];
        String last = arr[arr.length-1];

        int i=0;
        while (i < arr.length)
        {
            if (first.charAt(i)==last.charAt(i))
            {
                i++;
            }
            else
            {
                break;
            }
        }
        return first.substring(0,i);
    }
    public static void main(String[] args) {
        String arr[] = {"geeks","geeksforgeeks","geek","geezer"};
        Arrays.sort(arr);
        System.out.println(LonComPref(arr));
    }
}
