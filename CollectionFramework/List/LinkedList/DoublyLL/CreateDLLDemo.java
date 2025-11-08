package List.LinkedList.DoublyLL;

class NodeDLL
{
    NodeDLL prev;
    int data;
    NodeDLL next;

    NodeDLL(int data)
    {
        this.prev = null;
        this.data = data;
        this.next = null;
    }
}

public class CreateDLLDemo
{
    public static void print(NodeDLL head)
    {
        NodeDLL temp = head;
        while (temp!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }

    }

    // insert at the head

    public static NodeDLL insertionAthead(int n,NodeDLL head)
    {
        NodeDLL t = new NodeDLL(n);
        t.next=head;
        t.prev=null;
        head.prev=t;
        head=t;
        return head;
    }
    public static void insertAtTail(NodeDLL head,int x)
    {
        NodeDLL temp = head;
        while (temp.next!=null)
        {
            temp=temp.next;
        }
        NodeDLL n = new NodeDLL(x);
        temp.next=n;
        n.prev=temp;
        n.next=null;
    }
    public static void insertAtMiddle(NodeDLL head,int x,int index)
    {
        NodeDLL t = new NodeDLL(x);
        NodeDLL s =head;

        for(int i=1;i<index-1;i++)
        {
            s=s.next;
        }
        NodeDLL r = s.next;
        s.next=t;
        t.next=r;
        r.prev=t;
        t.prev=s;

    }


    public static void main(String[] args) {
        NodeDLL a = new NodeDLL(4);
        NodeDLL b = new NodeDLL(10);
        NodeDLL c = new NodeDLL(2);
        NodeDLL d = new NodeDLL(99);
        NodeDLL e = new NodeDLL(13);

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



        // Insert node at head
        System.out.println("Insertion at head : ");
        NodeDLL newHead = insertionAthead(100,a);
        print(newHead);

        System.out.println();

        // Insert at Tail
        System.out.println("Insert at Tail : ");
        insertAtTail(newHead,15);
        print(newHead);

        System.out.println();
        System.out.println("Insert at middle");
        // To insert at middle using specific index position
        insertAtMiddle(newHead,70,2);
        print(newHead);
    }
}
