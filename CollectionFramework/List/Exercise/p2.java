//package List.Exercise;
//
//class p2Node
//{
//    int data;
//    p2Node next;
//
//    p2Node(int data)
//    {
//        this.data=data;
//        this.next=null;
//    }
//}
//
//
//public class p2
//{
//    public p2Node head;
//
//    public void addFirst(int data)
//    {
//        p2Node newNode = new p2Node(data);
//        if (head==null)
//        {
//            head=newNode;
//            return;
//        }
//        newNode.next=head;
//        head = newNode;
//    }
//
//    public void addLast(int data)
//    {
//        p2Node newNode = new p2Node(data);
//        if (head==null)
//        {
//            head=newNode;
//            return;
//        }
//        p2Node currNode =head;
//        while (currNode.next!=null)
//        {
//            currNode=currNode.next;
//        }
//        currNode.next=newNode;
//
//    }
//
//    public void deleteFirst()
//    {
//        if (head==null)
//        {
//            System.out.println("The list is empty");
//            return;
//        }
//        head=head.next;
//    }
//    public void deleteLast()
//    {
//        if (head == null)
//        {
//            System.out.println("The list is empty ...");
//            return;
//        }
//        if (head.next==null)
//        {
//            head=null;
//            return;
//        }
//        p2Node secondLast = head;
//        p2Node lastNode = head.next;
//
//        while (lastNode.next != null)
//        {
//            secondLast = secondLast.next;
//            lastNode = lastNode.next;
//        }
//        secondLast.next=null;
//    }
//
//    public p2Node deletemid()
//    {
//        if (head==null || head.next == null)
//        {
//            return null;
//        }
//        p2Node curr = null;
//        p2Node slow = head;
//        p2Node fast = head;
//
//        while (fast != null && fast.next != null)
//        {
//            curr = slow;
//            slow = slow.next;
//            fast=fast.next.next;
//        }
//        curr.next=curr.next.next;
//        System.out.println(slow.data);
//        return head;
//    }
//
//    public void print()
//    {
//        p2Node currNode =head;
//        while (currNode != null)
//        {
//            System.out.print(currNode.data+" -> ");
//            currNode=currNode.next;
//        }
//
//        System.out.print("null");
//    }
//    public static void main(String[] args) {
//        p2 p = new p2();
//        p.addFirst(2);
//        p.addFirst(1);
//        p.print();
//
//        System.out.println();
//        p.addLast(3);
//        p.print();
//
//        System.out.println();
//        p.addLast(4);
//        p.print();
//
//        System.out.println();
//
//        p.deletemid();
//        p.print();
//
////        p.deleteFirst();
////        p.print();
////
////        System.out.println();
////
////        p.deleteLast();
////        p.print();
//
//
//    }
//}
//
