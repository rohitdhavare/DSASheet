package Top50Que;

public class AddMinCharToBaPalindrome {

    static String makePalindrome(String str) {
        int n = str.length();
        int res = 0;
        int start = 0;
        int end = n - 1;

        while (start < end) {
            if (str.charAt(start) == str.charAt(end)) {
                start++;
                end--;
            } else {
                res++;
                start = 0;
                end = n - res - 1;
            }
        }

        // Add the required characters in reverse from prefix to make it palindrome
        StringBuilder prefix = new StringBuilder(str.substring(n - res));
        prefix.reverse();
        return prefix.toString() + str;
    }

    public static void main(String[] args) {
        String str = "abcbaa";
        String result = makePalindrome(str);

        System.out.println("Minimum characters to add: " + (result.length() - str.length()));
        System.out.println("Palindrome formed: " + result);
    }
}
