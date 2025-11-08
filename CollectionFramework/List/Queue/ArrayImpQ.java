
// Queue Implementation using Array in java

package List.Queue;

public class ArrayImpQ
{
    static class queueA
    {
         int r = -1;
         int f = -1;
         int[] arr = new int[5];
         int size = 0;

        public void add(int val)
        {
            if (r==arr.length-1)
            {
                System.out.println("Queue are full");
                return;
            }
            if (f==-1)      // add first element in queue at this condition only
            {
                f=r=0;
                arr[0]=val;
            }
            else {
                arr[++r]=val;
            }
            size++;
        }
        public int remove()
        {
            if (size==0)
            {
                System.out.println("Queue is Empty");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
        }
        public void display()
        {
            if (size==0)
            {
                System.out.println("Queue is Empty");
                return;
            }
            else
            {
                for (int i=f;i<=r;i++)
                {
                    System.out.print(arr[i]+" ");
                }
                System.out.println();
            }
        }

        public int peek()
        {
            if (size==0)
            {
                System.out.println("Queue is Empty");
                return-1;
            }
            else {
                return arr[f];
            }

        }
    }


    public static void main(String[] args) {
        queueA q = new queueA();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(50);

        q.display();
        q.remove();
        q.display();

        System.out.println(q.peek());
    }
}
