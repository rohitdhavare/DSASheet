package Top50Que;

import java.util.*;

public class WordBreak {
    public static boolean breakwd(String s, List<String> wd) {
        HashSet<String> dict = new HashSet<>(wd);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;  // Empty string can always be segmented

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[s.length()];
    }

    public static void main(String[] args) {
        String s = "leetcode";
        List<String> wd = Arrays.asList("leet", "code");
        System.out.println(breakwd(s, wd));  // Output: true
    }
}
