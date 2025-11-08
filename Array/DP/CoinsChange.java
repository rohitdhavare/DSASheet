package DP;

import java.util.Arrays;

class CoinsChange {
    int[][] dp;
    public int findsoln(int[] coins,int n,int amount,int[][] dp)
    {
        if (n == 0) return (amount == 0) ? 0 : (int)1e9;
        if(amount==0)return 0;
        if(dp[n][amount]!=-1)return dp[n][amount];
        if(coins[n-1]<=amount)
        {
            dp[n][amount] = Math.min(1 + findsoln(coins, n, amount - coins[n - 1], dp),findsoln(coins, n - 1,amount, dp));
        }
        else
        {
            //dp[n][amount] = findsoln(coins,n-1,amount,dp);
            dp[n][amount] = findsoln(coins, n - 1, amount, dp);
        }
        return dp[n][amount];
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        dp = new int[n+1][amount+1];
        for (int i = 0; i <= n; i++)
        {
            Arrays.fill(dp[i], -1);
        }
        int ans = findsoln(coins, n, amount, dp);
        return (ans >= 1e9) ? -1 : ans;
    }
}
