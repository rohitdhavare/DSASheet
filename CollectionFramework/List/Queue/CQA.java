package List.Queue;
public class CQA
{
    static class CQ
    {
        private int rear=-1;
        private int front = -1;
        int[] arr = new int[5];
        int size=0;

        public void add(int val)
        {
            if (size==0)
            {
                front=rear=0;
                arr[0]=val;
            } else if (size==arr.length) {
                System.out.println("The Queue is full");
            } else if (rear<arr.length-1) {
                arr[++rear]=val;
            } else if (rear==arr.length) {
                rear=0;
                arr[0]=val;
            }
            size++;
        }

        public int remove()
        {
            if (size==0)
            {
                System.out.println("The Queue is Empty");
                return -1;
            } else{
                int x = arr[front];
                if (front==arr.length-1)
                {
                    front=0;
                }
                else{
                    front++;
                }
                size--;
                return x;
            }

        }

        public int peek()
        {
            if (size==0)
            {
                System.out.println("The Queue is Empty");
                return -1;
            }
            else
            {
                return arr[front];
            }
        }

        public void display()
        {
            if (front<=rear)
            {
                for (int i=front;i<=rear;i++)
                {
                    System.out.print(arr[i]+" ");
                }
            }
            else
            {
                for (int i=front;i<arr.length;i++)
                {
                    System.out.print(arr[i]+" ");
                }
                for (int i=0;i<=rear;i++)
                {
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
    public static void main(String[] args) {
        CQ cq = new CQ();
        cq.add(10);
        cq.add(20);
        cq.add(30);
        cq.add(40);
        cq.add(50);
        cq.display();
        System.out.println();
        cq.remove();
        System.out.println();
        cq.display();
        System.out.println();
        System.out.println(cq.peek());

    }
}