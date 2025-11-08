package BasicCommonQues;
import java.util.Scanner;
public class CheckArmstrongNumber
{
    public static int findlength(int temp)
    {
        int leng = 0;
        while (temp!=0)
        {
            temp=temp/10;
            leng+=1;
        }
        return leng;
    }
    public static void FindArm(int n,int leng)
    {
        int temp = n;
        int arm=0;
        while(temp!=0)
        {
            int rem = temp%10;
            arm += Math.pow(rem,leng);
            temp=temp/10;
        }
        if(n==arm)
        {
            System.out.println("Yes 😁😉😍 Armstrong Number !!! ");
        }else {
            System.out.println("Not Armstrong Number");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int leng = findlength(n);
        System.out.println("Length : "+leng);
        FindArm(n,leng);
    }
}
