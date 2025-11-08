package List;

public class P1
{
    public static void main(String[] args) {
        int i=0;
        int count = args.length;
        String string;

        System.out.println("Number of arguments : "+count);
        while (i<count)
        {
            string = args[i];
            i++;
            System.out.println(i+" : "+" Java is "+string+"!");
        }
    }
}
