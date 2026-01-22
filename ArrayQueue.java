public class ArrayQueue {
    int[] arr;
    int front,rear,size;
    ArrayQueue(int capacity){
        arr = new int[capacity];
        front = rear = size = 0;
    }
    void enqueue(int value){
        if (size==arr.length) {
            int[] newArr = new int[arr.length * 2];
            for (int i = 0; i < size; i++)
                newArr[i] = arr[i];
            arr = newArr;
        }
            arr[rear++] = value;
            size++;
    }
    int dequeue() {
        if (size == 0) return -1;
        int value = arr[0];
        for (int i = 1; i < size; i++)
            arr[i - 1] = arr[i];
        rear--;
        size--;
        return value;
    }
    int peek(){
        if (size==0) return -1;
        return arr[0];
    }
    void minMax(){
        int min = arr[0],max = arr[0];
        for(int i = 0; i<size; i++){
            if (arr[i]<min) min = arr[i];
            if (arr[i]>max) max = arr[i];
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }

    public static void main(String[] args) {
        // Initial size = 3 (as given in assignment)
        ArrayQueue q = new ArrayQueue(3);

        // Insert elements: 10, 20, 30, 40
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        // Queue full here, next enqueue will resize
        q.enqueue(40);   // resizing occurs here

        // Peek element
        System.out.println("Front element: " + q.peek());

        // Dequeue one element
        System.out.println("Deleted: " + q.dequeue());

        // Peek again
        System.out.println("Front element after dequeue: " + q.peek());

        // Find min and max
        q.minMax();
    }
}
