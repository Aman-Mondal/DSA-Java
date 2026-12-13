public class queues {
    public static class QueueB {
        static int[] arr;
        static int size;
        static int rear;

        public QueueB(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
        }
        public boolean isEmpty() {
            return rear == -1;
        }
        public void add(int data) {
            if(rear==size-1) {
                System.out.println("Queue is Full");
                return;
            }
            rear+=1;
            arr[rear] = data;
        }
        public int remove() {
            if(isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            int front = arr[0];
            for(int i=0;i<rear;i++) {
                arr[i] = arr[i+1];
            }
            rear = rear -1;
            return front;
        }
        public int peek() {
            if(isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[0];
        }
    }
    public static void main(String[] args) {
        QueueB q = new QueueB(5);
        q.add(10);
        q.add(12);
        q.peek();
        q.remove();
    }
}
