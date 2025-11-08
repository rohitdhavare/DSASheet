package BasicCommonQues;

import java.util.Scanner;

public class FindArmstrongnumberswithinrange
{
    public static int findLeng(int n)
    {
        int len = 0;
        while(n!=0)
        {
            n = n/10;
            len ++;
        }
        return len;
    }
    public static int findarm(int n,int leng)
    {
        int rem = 0;
        int temp = n;
        int arm=0;
        while(temp!=0)
        {
            rem = temp%10;
            arm+=Math.pow(rem,leng);
            temp=temp/10;
        }

        if(arm==n)
        {
            return arm;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start : ");
        int start = sc.nextInt();
        System.out.println("Enter end : ");
        int end = sc.nextInt();
        for (int i=start;i<=end;i++)
        {
            int leng = findLeng(i);
            int num = findarm(i,leng);
            if (num!=-1)
            {
                System.out.println(num);
            }
        }
    }
}
