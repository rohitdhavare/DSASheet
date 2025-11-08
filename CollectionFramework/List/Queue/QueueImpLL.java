// Queue Implementation using Linked List in Java....

package List.Queue;


public class QueueImpLL
{

    static class Node
    {
        int data;
        Node next;
        public Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }

    static class queueLL
    {
        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int data)
        {
            Node newNode = new Node(data);

            if (size==0)
            {
                head = tail = newNode;
            }
            else {
                tail.next=newNode;
                tail=newNode;
            }
            size++;
        }

        public int peek()
        {
            if (size==0)
            {
                System.out.println("The Queue is Empty ");
                return -1;
            }
            return head.data;
        }

        public int remove()
        {
            if (size==0)
            {
                System.out.println("The Queue is Empty ");
                return -1;
            }
            int x = head.data;
            head=head.next;
            size--;
            return x;
        }
        public void display()
        {
            if (size==0)
            {
                System.out.println("The Queue is Empty ");
                return;
            }
            else
            {
                Node t = head;
                while (t!=null)
                {
                    System.out.print(t.data+" ");
                    t=t.next;
                }
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        queueLL q = new queueLL();
        q.add(10);
        q.add(20);
        q.add(25);
        q.add(30);
        q.add(40);

        q.display();

        System.out.println(q.peek());

        System.out.println("Remove element : "+q.remove());

        q.display();

        System.out.println(q.peek());


    }
}
