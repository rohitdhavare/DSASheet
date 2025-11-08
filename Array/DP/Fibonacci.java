package DP;

import java.util.Arrays;

public class Fibonacci
{
    static int[] dp = new int[1001];
    public Fibonacci()
    {
        Arrays.fill(dp,-1);
    }
    public static final int mod=1000000007;
    public static int fibo(int n)
    {
        if(dp[n]!=-1)return dp[n];
        if(n<=1)return dp[n]=n;
        return dp[n]=(fibo(n-1)+fibo(n-2))%mod;
    }
    public static void main(String[] args) {
        Fibonacci fb = new Fibonacci();
        int n = 5;
        System.out.println(fb.fibo(n));
    }
}