package List.Exercise;

class NodeEx2
{
    int data;
    NodeEx2 next;
    public NodeEx2(int data)
    {
        this.data = data;
        this.next=null;
    }
}
public class Ex2
{
    public NodeEx2 head;

    public void addFirst(int data)
    {
        NodeEx2 newNode = new NodeEx2(data);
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
        NodeEx2 newNode = new NodeEx2(data);
        if (head == null)
        {
            head=newNode;
            return;
        }
        NodeEx2 currNode = head;
        while (currNode.next!=null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }
    public void print()
    {
        if (head==null)
        {
            System.out.println("List is empty");
        }
        NodeEx2 currNode = head;
        while (currNode!=null)
        {
            System.out.print(currNode.data+" -> ");
            currNode=currNode.next;
        }
        System.out.print("null");
    }

    public void reverseLL()
    {
        if (head==null|| head.next==null)
        {
            return;
        }
        NodeEx2 prev = null;
        NodeEx2 curr = head;
        while (curr!=null)
        {
            NodeEx2 next = curr.next;
            curr.next=prev;

            //updates

            prev=curr;
            curr=next;
        }
        head=prev;
    }




    public static void main(String[] args) {
        Ex2 e = new Ex2();
        e.addFirst(30);
        e.addFirst(20);
        e.addFirst(10);
        e.addLast(40);

        e.print();
        System.out.println();

        e.reverseLL();
        e.print();

    }
}
