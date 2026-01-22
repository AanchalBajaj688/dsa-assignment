class DoublyLinkedList{
    class Node{
        int data;
        Node prev,next;
        Node(int data){
            this.data = data;
        }
    }
    Node  head, tail;
    void insertAtBeginning(int data){
        Node newNode = new Node(data);
        if (head==null){
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }
    void insertAtEnd(int data){
        Node newNode = new Node(data);
        if (tail==null){
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    void displayForward(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void displayBackward(){
        Node temp = tail;
        while (temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    void deleteFirst(){
        if (head==null) return;
        if (head==tail){
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }
    void deleteLast(){
        if (tail==null) return;
        if (head == tail){
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }
    void deleteByValue(int value){
        Node temp = head;
        while (temp!=null && temp.data!=value){
            temp = temp.next;
        }
        if (temp==null) return;
        if (temp==head) deleteFirst();
        else if (temp == tail) deleteLast();
        else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }
    void deleteBeforeValue(int value){
        Node temp = head;
        while (temp!=null && temp.data != value){
            temp = temp.next;
        }
        if (temp==null || temp.prev==null) return;
        if (temp.prev==head) deleteFirst();
        else {
            temp.prev.prev.next = temp;
            temp.prev = temp.prev.prev;
        }
    }
    void deleteAfterValue(int value){
        Node temp = head;
        while (temp!=null && temp.data!=value){
            temp = temp.next;
        }
        if (temp == null || temp.next == null) return;
        if (temp.next == tail) deleteLast();
        else {
            temp.next.next.prev = temp;
            temp.next = temp.next.next;
        }
    }
    void findMinMax() {
        int min = head.data;
        int max = head.data;
        Node temp = head;
        while (temp != null) {
            if (temp.data < min) min = temp.data;
            if (temp.data > max) max = temp.data;
            temp = temp.next;
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }

    public static void main(String[] args) {

        DoublyLinkedList dll = new DoublyLinkedList();

        // 1. Insert at beginning: 10, 20
        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);

        // 2. Insert at end: 30, 40, 5, 50
        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(5);
        dll.insertAtEnd(50);

        // 3. Display list
        System.out.println("Forward Traversal:");
        dll.displayForward();

        System.out.println("Backward Traversal:");
        dll.displayBackward();

        // 4. Delete first node
        dll.deleteFirst();
        System.out.println("After deleting first node:");
        dll.displayForward();

        // 5. Delete last node
        dll.deleteLast();
        System.out.println("After deleting last node:");
        dll.displayForward();

        // 6. Delete node by value (20)
        dll.deleteByValue(20);
        System.out.println("After deleting value 20:");
        dll.displayForward();

        // 7. Delete node before value (30)
        dll.deleteBeforeValue(30);
        System.out.println("After deleting before value 30:");
        dll.displayForward();

        // 8. Delete node after value (20)
        dll.deleteAfterValue(20);
        System.out.println("After deleting after value 20:");
        dll.displayForward();

        // 9. Find minimum and maximum
        dll.findMinMax();

    }
}