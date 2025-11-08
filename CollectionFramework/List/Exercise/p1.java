package List.Exercise;

class Node
{
    int data;
    Node next;
    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
public class p1
{
    Node head;

    public void addFirst(int data)
    {
        Node newNode = new Node(data);

        if (head==null)
        {
            head=newNode;
            return;
        }

        newNode.next=head;
        head=newNode;
    }

    public Node reverse(Node head)
    {
        Node curr = head;
        Node prev = null;
        Node next = null;

        while (curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;


        }
        return prev;
    }
    public Node findmiddle(Node head)
    {
        Node rabit = head;
        Node turtle = head;
        while (rabit.next!= null&& rabit.next.next!=null)
        {
            rabit=rabit.next.next;
            turtle=turtle.next;
        }
        return turtle;
    }


    public boolean palid()
    {
        if(head==null|| head.next==null)
        {
            return true;
        }
        Node middle = findmiddle(head);
        Node SLF = reverse(middle.next);
        Node FLS = head;
        while (SLF != null)
        {
            if (FLS.data != SLF.data)
            {
                return false;
            }
            SLF=SLF.next;
            FLS=FLS.next;
        }
        return true;
    }

    public void print()
    {
        Node curr = head;
        while (curr != null)
        {
            System.out.print(curr.data+" -> ");
            curr=curr.next;
        }
        System.out.print("null");

    }
    public static void main(String[] args) {
        p1 p = new p1();
        p.addFirst(4);
        p.addFirst(2);
        p.addFirst(2);
        p.addFirst(1);
        p.print();

        System.out.println();

        System.out.println("Is palidromic : "+p.palid());
    }
}
