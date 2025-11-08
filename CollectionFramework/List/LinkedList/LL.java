package List.LinkedList;
class Node
{
    String data;
    Node next;

    Node(String data)
    {
        this.data=data;
        this.next=null;
    }
}
public class LL {
    public Node head;
    // operations add.....> fisrt,last,print

    public void addFirst(String data)
    {
        Node newNode = new Node(data);
        if (head == null)
        {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void addLast(String data)
    {
        Node newNode = new Node(data);
        if (head == null)
        {
            head = newNode;
            return;
        }
        Node currNode = head;       // first offall create teprarlay new node and assign them into head
        while (currNode.next != null)
        {
            currNode = currNode.next;
        }
        currNode.next = newNode;

    }

    public void print()
    {
        if (head==null)
        {
            System.out.println("List is empty");
        }
        else
        {
            Node currNode = head;       // first offall create teprarlay new node and assign them into head
            while (currNode != null)
            {
                System.out.print(currNode.data+" --> ");
                currNode = currNode.next;
            }
            System.out.print("Null");
        }
    }
    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst("a");
        list.addFirst("is");
        list.print();
        System.out.println();
        list.addLast("List");
        list.print();

        System.out.println();
        list.addFirst("this");
        list.print();
    }
}
