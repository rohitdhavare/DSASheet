package List.LinkedList.DoublyLL;

import org.w3c.dom.Node;

class NodeEx
{
    NodeEx prev;
    int data;
    NodeEx next;

    public NodeEx(int data)
    {
        this.prev = null;
        this.data=data;
        this.next=null;
    }
}
public class exdll
{
    // insertAthead() ,  insertAttail()  , insertAtmiddle() , print()

    public NodeEx insertAthead(NodeEx head,int data)
    {
        NodeEx newNode = new NodeEx(data);
        newNode.next=head;
        newNode.prev=null;
        head.prev=newNode;
        head=newNode;

        return head;
    }

    public void insertAttail(NodeEx head,int data)
    {
        NodeEx curr = head;
        NodeEx newNode = new NodeEx(data);
        while (curr.next!=null)
        {
            curr=curr.next;
        }
        curr.next=newNode;
        newNode.prev=curr;
        newNode.next=null;
    }

    public void insertAtmiddle(NodeEx head,int data)
    {
        NodeEx prev = null;
        NodeEx slow=head;
        NodeEx fast=head;
        while (fast!=null && fast.next!=null)
        {
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
        }
        NodeEx newNode = new NodeEx(data);

        prev.next=newNode;
        newNode.next=slow;
        slow.prev=newNode;
        newNode.prev=prev;
    }

    public void print(NodeEx head)
    {
        if (head==null)
        {
            System.out.println("List is empty ");
            return;
        }
        NodeEx curr = head;
        while (curr!=null)
        {
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
    }


    public static void main(String[] args) {
        exdll e = new exdll();

        NodeEx a = new NodeEx(10);
        NodeEx b = new NodeEx(20);
        NodeEx c = new NodeEx(30);
        NodeEx d = new NodeEx(40);

        a.prev=null;
        a.next=b;
        b.prev=a;

        b.next=c;
        c.prev=b;

        c.next=d;
        d.prev=c;

        d.next=null;

        e.print(a);
        System.out.println();

        NodeEx newNode = e.insertAthead(a,5);
        e.print(newNode);

        System.out.println();

        e.insertAttail(newNode,50);
        e.print(newNode);

        System.out.println();

        e.insertAtmiddle(newNode,75);
        e.print(newNode);
    }
}
