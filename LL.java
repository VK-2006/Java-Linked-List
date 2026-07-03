public class LL{
    Node head;
    private int size;
    public LL() {
        size = 0;
    }
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            size++;
            return;
        }
        newNode.next = head;
        head = newNode;
        size++;
    }
    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            size++;
            return;
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
        size++;
    }
    public void addPos(int pos,int data){
        if(head == null){
            System.out.println("Invalid Position...");
            return;
        }
        if(pos == 0){
            addFirst(data);
            return;
        }
        Node currNode = head;
        for(int i = 0;i < pos - 1;i++){
            if(currNode == null){
                System.out.println("Invalid Position...");
                return;
            }
            currNode = currNode.next;
        }
        Node newNode = new Node(data);
        newNode.next = currNode.next;
        currNode.next = newNode;
        size++;
    }
    public void removeFirst(){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        head = head.next;
        size--;
    }
    public void removeLast(){
        if(head == null){
            System.out.println("Invalid Position...");
            return;
        }
        if(head.next == null){
            head = null;
            size--;
            return;
        }
        Node currNode = head;
        while(currNode.next.next != null){
            currNode = currNode.next;
        }
        currNode.next = null;
        size--;
    }
    public void removePos(int pos){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        if(pos == 0){
            removeFirst();
            return;
        }
        Node currNode = head;
        for(int i = 0;i < pos - 1;i++){
            if(currNode.next == null){
                System.out.println("Invalid Position...");
                return;
            }
            currNode = currNode.next;
        }
        if (currNode.next == null) {
            System.out.println("Invalid Position...");
            return;
        }
        currNode.next = currNode.next.next;
        size--;
    }
    public void printList(){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }
    public int getSize(){
        return size;
    }
    public void Reverse(){
        if(head == null || head.next == null){
            return;
        }
        Node prevNode = head;
        Node currNode = head.next;
        while(currNode != null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }
    public void findIndex(int num){
        //int size = 0;
        Node currNode = head;
        while(currNode != null){
            if(currNode.data == num){
                System.out.println(num + " is Found at Index : " + size);
                return;
            }
            currNode = currNode.next;
            size++;
        }
            System.out.println("The number is not present at the LinkedList...");
    }
    public void deleteGreaterThan25(){
        if(head == null){
            return;
        }
        if(head.data >= 25){
            head = head.next;
        }
        Node currNode = head;
        while(currNode != null && currNode.next != null){
            if(currNode.next.data >= 25){
                currNode.next = currNode.next.next;
            }
            currNode = currNode.next;
        }
    }
    public void NodeReverse(){
        if(head == null || head.next == null || head.next.next == null){
            return;
        }
        Node first = head;
        Node last = head;
        while(last.next != null){
            last = last.next;
        }
        Node previous = null;
        Node current = head.next;
        while(current != last){
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        first.next.next = last;
        first.next = previous;
    }
    public void SwapAdjacentNodes(){
        if(head == null || head.next == null){
            return;
        }
        Node previous = null;
        Node current = head;
        head = head.next;
        while(current != null && current.next != null){
            Node next = current.next;
            Node next1 = next.next;
            next.next = current;
            current.next = next1;
            if(previous != null){
                previous.next = next;
            }
            previous = current;
            current = next1;
        }
    }
    public static void main(String[] args) {
        LL m = new LL();
        m.addFirst(1);
        m.addFirst(2);
        m.addFirst(3);
        m.addFirst(4);
        m.addFirst(5);
        m.printList();
        m.SwapAdjacentNodes();
        m.printList();
    }
}