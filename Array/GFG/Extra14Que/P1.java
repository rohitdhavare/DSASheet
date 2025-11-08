package GFG.Extra14Que;
public class P1
{
    public static int findsumzero(int[] arr,int fee)
    {
        int buy=0;
        int sell=0;
        int profit =0;
        int result=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>=arr[i-1])
            {
                sell++;
            }
            else {
                profit += arr[sell]-arr[buy];
                sell=buy=i;

            }
            result+=profit-fee;
            System.out.println(result);
        }

        profit+=arr[sell]-arr[buy];
        result=profit-fee;
        return result;
    }
    public static void main(String[] args) {
        int[] prices = {1,3,2,8,4,9};
        int fee=2;
        System.out.println("Fee : "+findsumzero(prices,fee));
    }
}