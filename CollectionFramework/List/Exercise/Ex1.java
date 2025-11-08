package List.Exercise;

class NodeEx
{
    int data;
    NodeEx next;
    NodeEx(int data)
    {
        this.data=data;
        this.next=null;
    }
}
public class Ex1
{
    // addfirst(), addLast() ,addmiddle(),  addAtSpecific position() ,print(),
    // deletefirst, deletelast  , deletemiddle(), deleteAtSpecific position()

    public NodeEx head;

    public void addFirst(int data)
    {
        NodeEx newNode = new NodeEx(data);
        if (head == null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }

    public void addLast(int data)
    {
        NodeEx newNode = new NodeEx(data);
        if (head == null)
        {
            head=newNode;
            return;
        }
        NodeEx currNode = head;
        while (currNode.next!=null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }

    public void addmiddle(int data)
    {
        NodeEx newNode = new NodeEx(data);
        NodeEx prev = null;
        NodeEx slow = head;
        NodeEx fast = head;

        while (fast!=null&&fast.next!=null)
        {
            prev = slow;
            slow=slow.next;
            fast=fast.next.next;
        }
        if (prev!=null)
        {
            prev.next=newNode;
            newNode.next=slow;
        }
    }

    public void addAtsp(int data,int index)
    {
        NodeEx newNode = new NodeEx(data);
        NodeEx curr = head;
        for (int i=1;i<index-1;i++)
        {
            curr=curr.next;
        }
        newNode.next=curr.next;
        curr.next=newNode;

    }

    public void print()
    {
        if (head==null)
        {
            System.out.println("List is empty");
        }
        NodeEx currNode = head;
        while (currNode!=null)
        {
            System.out.print(currNode.data+" -> ");
            currNode=currNode.next;
        }
        System.out.print("null");
    }

    public void delFirst()
    {
        if (head==null)
        {
            System.out.println("List is empty ... ");
            return;
        }
        head=head.next;

    }

    public void delLast()
    {
        if (head==null)
        {
            System.out.println("List is empty ... ");
            return;
        }

        NodeEx secondlast = head;
        NodeEx last = head.next;


        while (last.next!=null)
        {
            secondlast=secondlast.next;
            last=last.next;
        }
        secondlast.next=null;

    }

    public void delmiddle()
    {
        NodeEx prev = null;
        NodeEx slow = head;
        NodeEx fast = head;

        while (fast!=null&&fast.next!=null)
        {
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
        }
        if (prev!=null)
        {
            prev.next=slow.next;
        }
    }


    public void delAtsp(int index)
    {
        NodeEx curr = head;

        for (int i=1;i<index-1;i++)
        {
            curr=curr.next;
        }
        curr.next=curr.next.next;

    }


    public static void main(String[] args) {
        Ex1 e = new Ex1();

        e.addFirst(30);
        e.addFirst(20);
        e.addFirst(10);

        e.addLast(40);

        e.print();
        System.out.println();

        e.addmiddle(15);

        e.print();
        System.out.println();

        e.addAtsp(25,4);
        e.print();

        System.out.println();

        e.delFirst();
        e.print();

        System.out.println();

        e.delLast();
        e.print();

        System.out.println();

        e.delmiddle();
        e.print();

        System.out.println();
        e.addFirst(10);
        e.print();

        System.out.println();

        e.delAtsp(2);
        e.print();
    }
}
