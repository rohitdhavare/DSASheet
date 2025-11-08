package List.Exercise;
class N
{
    int data;
    N next;
    N(int data)
    {
        this.data=data;
        this.next=null;
    }
}

public class p4
{
    private N head;

    public static void printList(N head) {
        N temp = head;
        int count = 0;  // To avoid infinite loops in case of a cycle
        while (temp != null && count < 10) {  // Limit to 10 nodes in case of a cycle
            System.out.print(temp.data + " -> ");
            temp = temp.next;
            count++;
        }
        System.out.println("...");
    }

    public static void cycle(N head)
    {
        N fast=head;
        N slow = head;

        // to check if cycle/loop are present or not
        while (fast!=null && fast.next!=null)
        {
            fast= fast.next.next;
            slow=slow.next;

            if (fast==slow)
            {
                break;
            }
        }

        if (slow==head)
        {
            while (fast.next!=slow)
            {
                fast=fast.next;
            }
            fast.next=null;
        }
        else if(slow==fast)
        {
            slow=head;
            while (slow.next != fast.next) {
                slow = slow.next;
                fast = fast.next;
            }
            fast.next = null;
            System.out.println("cycle removed");
        }

    }

    public static void main(String[] args) {
        N head = new N(1);
        head.next=new N(2);
        head.next.next=new N(3);
        head.next.next.next=new N(4);
        head.next.next.next.next=new N(5);
        head.next.next.next.next.next=head.next;


        System.out.println("List before removing cycle (Limited View):");
        printList(head);
        cycle(head);
        System.out.println("List after removing cycle:");
        printList(head);
    }
}
