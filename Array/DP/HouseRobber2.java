package DP;

import java.util.Arrays;

class HouseRobber2 {
    int[] dp = new int[101];

    public int findsoln(int[] arr,int n)
    {
        if(n<=0)return 0;
        if (n == 1) return arr[0];
        if(dp[n]!=-1)return dp[n];

        return dp[n]=Math.max(findsoln(arr,n-1),arr[n-1]+findsoln(arr,n-2));
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int[] skiplast = new int[nums.length-1];
        int[] skipfirst = new int[nums.length-1];
        for(int i=0;i<n-1;i++)
        {
            skiplast[i]=nums[i];
            skipfirst[i]=nums[i+1];
        }
        Arrays.fill(dp,-1);
        int resskiplast = findsoln(skiplast,n-1);
        Arrays.fill(dp,-1);
        int resskipfirst = findsoln(skipfirst,n-1);

        return Math.max(resskiplast,resskipfirst);
    }
}