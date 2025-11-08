package Top50Que;

public class WordWrapOptimized {
    public static int wordWrap(int[] words, int maxWidth) {
        int n = words.length;
        int[] dp = new int[n + 1];  // dp[i] = min cost from word i to end
        int INF = Integer.MAX_VALUE;

        dp[n] = 0;  // Base case: no cost for wrapping 0 words

        // Fill dp[] from n-1 to 0
        for (int i = n - 1; i >= 0; i--) {
            int len = -1;  // initialize as -1 because no space before first word
            dp[i] = INF;

            for (int j = i; j < n; j++) {
                len += (words[j] + 1); // 1 space between words

                if (len > maxWidth)
                    break;

                int cost = (j == n - 1) ? 0 : (maxWidth - len) * (maxWidth - len);

                if (dp[j + 1] != INF && cost + dp[j + 1] < dp[i]) {
                    dp[i] = cost + dp[j + 1];
                }
            }
        }

        return dp[0];
    }

    public static void main(String[] args) {
        int[] words = {3, 2, 2, 5};
        int maxWidth = 6;
        System.out.println("Minimum Cost: " + wordWrap(words, maxWidth));
    }
}
