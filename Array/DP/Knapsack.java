package DP;
public class Knapsack
{
    public static int findknapsack(int[] wt,int[] pr,int[][] dp,int w,int n)
    {
        if(n==0)return 0;
        if(w==0)return 0;
        if(dp[n][w]!=-1)return dp[n][w];
        if(wt[n-1]<=w)
        {
            return dp[n][w]=Math.max(pr[n-1]+findknapsack(wt,pr,dp,w-wt[n-1],n-1),findknapsack(wt,pr,dp,w,n-1));

        }else {
            return dp[n][w]=findknapsack(wt,pr,dp,w,n-1);
        }
    }
    public static int knapsackp(int[] wt,int[] pr,int w)
    {
        int n = pr.length;
        int[][] dp = new int[n+1][w+1];
        for(int i=0;i<=n;i++) {
            for (int j = 0; j <= w; j++)
            {
                dp[i][j]=-1;
            }
        }
        return findknapsack(wt,pr,dp,w,n);
    }
    public static void main(String[] args) {
        int[] pr = {3,4,5,6};
        int[] wt = {2,3,4,1};
        int w = 8;
        System.out.println(knapsackp(wt,pr,w));
    }
}