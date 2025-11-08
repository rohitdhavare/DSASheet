// Detecting a cycle in the linkedlist
// called as floyds algoritham method or Hare Turtle method

package List.Exercise;

class Noden
{
    int data;
    Noden next;
    Noden(int data)
    {
        this.data=data;
        this.next=null;
    }
}
public class p3
{
    public static boolean cycle(Noden head)
    {
        Noden rabit = head;
        Noden turtle = head;
        if (head==null)
        {
            return false;
        }
        while (rabit!=null&&rabit.next!=null)
        {
            rabit=rabit.next.next;
            turtle=turtle.next;
            if (rabit==turtle)
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Noden head = new Noden(1);
        head.next=new Noden(2);
        head.next.next=new Noden(3);
        head.next.next.next=new Noden(4);
        head.next.next.next.next=head.next;// create a cycle

        System.out.println("Is cycle : "+cycle(head));
    }
}
