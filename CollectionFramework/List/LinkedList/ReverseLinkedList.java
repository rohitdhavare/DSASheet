// iteartive way

package List.LinkedList;

class Nodes
{
    int data;
    Nodes next;
    Nodes(int data)
    {
        this.data=data;
        this.next=null;
    }
}
public class ReverseLinkedList
{
    public Nodes head;
    public void addFirst(int data)
    {
        Nodes newNode = new Nodes(data);
        if (head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public void addLast(int data)
    {
        Nodes newNode = new Nodes(data);
        if (head==null)
        {
            head=newNode;
            return;
        }
        Nodes currNode = head;
        while (currNode.next != null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }

    public void print()
    {
        Nodes currNode = head;
        while (currNode != null)
        {
            System.out.print(currNode.data+" -> ");
            currNode=currNode.next;
        }
        System.out.print("null");
    }

    public void reveserLinedList()
    {
        if (head == null || head.next==null)
        {
            return;
        }
        Nodes prevNode = null;
        Nodes currNode = head;
        Nodes nextNode = null;

        while (currNode != null)
        {
            nextNode=currNode.next;
            currNode.next=prevNode;

            // swapping the nodes .... :)
            prevNode=currNode;
            currNode=nextNode;
            head=prevNode;

            // prevNode = a
            // currNode = b
            // nextNode = c
            // head     = ha 1 temp variable ahe

            // a = b;
            // b = c;
            // c = head;
        }

    }

    public static void main(String[] args)
    {
        ReverseLinkedList rs = new ReverseLinkedList();
        rs.addFirst(20);
        rs.addFirst(10);
        rs.addLast(30);
        rs.addLast(40);

        rs.print();

        System.out.println();

        rs.reveserLinedList();
        rs.print();

    }
}
