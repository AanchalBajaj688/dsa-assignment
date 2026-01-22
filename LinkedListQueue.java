public class LinkedListQueue {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

        Node front,rear;
        void enqueue(int value){
            Node newNode = new Node(value);
            if (rear == null){
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }
        int dequeue(){
            if (front==null) return -1;
            int value = front.data;
            front = front.next;
            if (front==null) rear = null;
            return value;
        }
        int peek(){
            if (front==null) return -1;
            return front.data;
        }
        void minMax(){
            Node temp = front;
            int min = temp.data, max = temp.data;
            while (temp!=null){
                if (temp.data<min) min = temp.data;
                if (temp.data>max) max = temp.data;
                temp = temp.next;
            }
            System.out.println("Min: " + min + ", Max: " + max);
        }

    public static void main(String[] args) {

        LinkedListQueue q = new LinkedListQueue();

        // Enqueue values
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        // Peek
        System.out.println("Front element: " + q.peek());

        // Dequeue
        System.out.println("Deleted: " + q.dequeue());

        // Peek again
        System.out.println("Front after dequeue: " + q.peek());

        // Min and Max
        q.minMax();

    }


    }

