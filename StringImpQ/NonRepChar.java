public class NonRepChar
{
    public static char nonRep(String s) {
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            boolean found = false;
            for (int j = 0; j < n; ++j) {
                if (i != j && s.charAt(i) == s.charAt(j)) {
                    found = true;
                    break;
                }
            }
            if (!found)
                return s.charAt(i);
        }
        return '$';     // it indicate none found
    }

    public static void main(String[] args) {
        String s = "geeks geeks";
        System.out.println(nonRep(s));
    }
}
//
//class Solution {
//    public int firstUniqChar(String s) {
//        int[] arr = new int[26];
//        for(char c : s.toCharArray())
//        {
//            arr[c-'a']++;
//        }
//        for(int i=0;i<s.length();i++)
//        {
//            if(arr[s.charAt(i)-'a']==1)
//            {
//                return i;
//            }
//        }
//        return -1;
//    }
//}
