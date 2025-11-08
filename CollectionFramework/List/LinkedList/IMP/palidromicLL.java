package List.LinkedList.IMP;

class Noden1
{
    int data;
    Noden1 next;
    Noden1(int data)
    {
        this.data=data;
        this.next=null;
    }
}

public class palidromicLL
{
    private Noden1 head;

    public void addFirst(int data)
    {
        Noden1 newNode = new Noden1(data);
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
        Noden1 newNode = new Noden1(data);
        if (head==null)
        {
            head=newNode;
            return;
        }
        Noden1 currNode =head;
        while (currNode.next != null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }

    public Noden1 findmiddle(Noden1 head)
    {
        Noden1 turtle = head;
        Noden1 rabit = head;

        while (rabit.next !=null && rabit.next.next!=null)
        {
            rabit=rabit.next.next;
            turtle=turtle.next;
        }
        return turtle;
    }
    public Noden1 reverse(Noden1 head)
    {
        Noden1 curr = head;
        Noden1 prev = null;
        Noden1 next = null;
        while (curr != null)
        {
            next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;

        }

        return prev;
    }

    public boolean pali()
    {
        if (head==null|| head.next==null)
        {
            return true;
        }

        Noden1 middle = findmiddle(head);
        Noden1 SHS = reverse(middle.next);

        Noden1 FHS = head;

        while (SHS != null)
        {
            if (FHS.data != SHS.data)
            {
                return false;
            }
            FHS=FHS.next;
            SHS=SHS.next;
        }


        return true;
    }

    public void print()
    {
        Noden1 currNode = head;
        while (currNode != null)
        {
            System.out.print(currNode.data+" -> ");
            currNode=currNode.next;
        }

        System.out.print("null");
    }


    public static void main(String[] args) {
        palidromicLL p = new palidromicLL();
        p.addFirst(2);
        p.addFirst(1);
        p.addLast(2);
        p.addLast(1);
        p.print();
        System.out.println();

        System.out.println("Is Palindromic: " + p.pali());

        System.out.println();
        p.print();
    }
}
