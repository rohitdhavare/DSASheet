// Remove the nth node from the list from at the end of the list

package List.LinkedList.IMP;

import java.util.*;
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
public class p1
{
    private Noden head;

    public void addFirst(int data)
    {
        Noden newNode = new Noden(data);
        if (head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head = newNode;
    }

    public void addLast(int data)
    {
        Noden newNode = new Noden(data);
        if (head==null)
        {
            head=newNode;
            return;
        }
        Noden currNode =head;
        while (currNode.next!=null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }


    public Noden removenNode(int n)
    {
        if (head.next==null)
        {
            return null;
        }
        int size = 0;
        Noden currNode = head;
        while (currNode != null)
        {
            currNode = currNode.next;
            size++;
        }

        if (n==size)
        {
            head = head.next;
            return head;
        }
        int searchNode = size-n;        // remove node
        Noden prev = head;
        int i=1;

        while (i<searchNode)
        {
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;

        return head;
    }

    public void print()
    {
        Noden currNode = head;
        while (currNode != null)
        {
            System.out.print(currNode.data+" -> ");
            currNode=currNode.next;
        }

        System.out.print("null");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the n th node :");
        int n = sc.nextInt();

        p1 p = new p1();
        p.addFirst(2);
        p.addFirst(1);
        p.addLast(3);
        p.addLast(4);
        p.addLast(5);
        p.print();
        System.out.println();

        p.removenNode(n);
        p.print();
    }
}
