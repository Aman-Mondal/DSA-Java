public class stackLL {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static class stackLinkedList {
        static Node head = null;

        public boolean isEmpty() {
            return head == null;
        }

        public void push(int data) {
            Node newNode = new Node(data);
            if(isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        public int pop() {
            if(isEmpty()) {
                System.out.println("Empty Stack");
                return -1;
            }
            int val = head.data;
            head = head.next;
            return val;
        }

        public int peek() {
            if(isEmpty()) {
                System.out.println("Empty Stack");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        stackLinkedList S = new stackLinkedList();
        S.push(11);
        S.push(23);
        S.push(14);
        S.push(21);
        S.pop();
        while(!S.isEmpty()) {
            System.out.println(S.peek());
            S.pop();
        }
    }
}
