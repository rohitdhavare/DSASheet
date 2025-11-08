package List.LinkedList.DoublyLL;

class Noden
{
    Noden prev;
    int data;
    Noden next;

    Noden(int data)
    {
        this.prev = null;
        this.data = data;
        this.next = null;
    }
}
public class DeleteNodes
{

    public static void print(Noden head)
    {
        Noden temp = head;
        while (temp!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }

    }
    public static Noden deleteAthead(Noden head)
    {
        head=head.next;
        head.prev=null;
        return head;
    }
    public static void deletetail(Noden head)
    {
        Noden temp = head;

        while (temp.next!=null)
        {
            temp=temp.next;
        }
        Noden r = temp.prev;
        r.next=null;
    }
    public static Noden deletemiddle(Noden head,int index)
    {
        Noden temp = head;
        for (int i=1;i<index-1;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;
        temp.next.prev=temp;
        return head;
    }
    public static void main(String[] args) {
        Noden a = new Noden(4);
        Noden b = new Noden(10);
        Noden c = new Noden(2);
        Noden d = new Noden(99);
        Noden e = new Noden(13);

        a.prev=null;
        a.next=b;

        b.prev=a;
        b.next=c;

        c.prev=b;
        c.next=d;

        d.prev=c;
        d.next=e;

        e.prev=d;
        e.next=null;

        // Print the DLL
        print(a);
        System.out.println();

        // delete the head
        Noden newhead = deleteAthead(a);
        print(newhead);
        System.out.println();

        // delete the tail
        deletetail(a);
        print(a);

        System.out.println();

        deletemiddle(a,2);
        print(a);


    }
}
