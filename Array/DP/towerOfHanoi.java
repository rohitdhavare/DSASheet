package DP;

public class towerOfHanoi
{
    public static long findsoln(int n,int from,int to,int aux)
    {
        if(n==0)return 0;
        long count1 = findsoln(n-1,from,aux,to);
        long count2 = findsoln(n-1,aux,to,from);
        return 1+count1+count2;
    }

    public static void main(String[] args) {

    }
}
