package List.Queue;

class Node1
{
    int data;
    Node1 next;
    Node1(int data)
    {
        this.data=data;
        this.next=null;
    }
}

public class P1
{
    Node1 head = null;
    Node1 tail = null;
    int size = 0;

    public void add(int data)
    {
        Node1 newNode = new Node1(data);
        if (size==0)
        {
            head=tail=newNode;
        } else {
            tail.next=newNode;
            tail=newNode;
        }
        size++;
    }

    public int remove()
    {
        if (size==0)
        {
            System.out.println("The Queue is Empty");
            return -1;
        }
            int x = head.data;
            head=head.next;
            size--;
        return x;
    }

    public void display()
    {
        Node1 t = head;
        if (size==0)
        {
            System.out.println("The Queue is Empty");
        }
        else {
            while (t!=null)
            {
                System.out.print(t.data+" -> ");
                t=t.next;
            }
            System.out.print("null");
        }
    }

    public int peek()
    {
        if (size==0)
        {
            System.out.println("The Queue is Empty");
            return -1;
        }
        int x = head.data;
        return x;
    }

    public static void main(String[] args) {
        P1 p = new P1();
        p.add(10);
        p.add(30);
        p.add(20);
        p.add(40);
        p.add(50);

        p.display();

        System.out.println();

        p.remove();
        p.display();

        System.out.println();

        System.out.println(p.peek());
    }
}