package DP;
class subsetsum {
    static Boolean[][] dp;
    static boolean findsoln(int[] arr,int n,int sum)
    {
        if(sum==0)
            return true;
        if(n==0)
            return false;
        if(dp[n][sum]!=null)
            return dp[n][sum];

        if(arr[n-1]<=sum)
        {
            return dp[n][sum]=findsoln(arr,n-1,sum-arr[n-1]) || findsoln(arr,n-1,sum);
        }else
        {
            return dp[n][sum]=findsoln(arr,n-1,sum);
        }
    }
    static Boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n = arr.length;

        dp = new Boolean[n+1][sum+1];
        return findsoln(arr,n,sum);
    }
}