package List.LinkedList;

class Node1
{
    String data;
    Node1 next;
    Node1(String data)
    {
        this.data = data;
        this.next = null;
    }
}
public class p1
{
    public Node1 head;
    public void addFirst(String data)
    {
        Node1 newNode = new Node1(data);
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
        Node1 newNode = new Node1(data);
        if (head == null)
        {
            head = newNode;
            return;
        }
        Node1 currNode = head;
        while (currNode.next != null)
        {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }
    public  void print()
    {
        if (head == null)
        {
            System.out.println("List is empty ...!");
        }
        else
        {
            Node1 currNode = head;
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