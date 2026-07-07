public class LL1{
    Node head;
    public class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }
    public void removeFirst(){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        head = head.next;
    }
    public void removeLast(){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        Node currNode = head;
        if(head.next == null){
            head = null;
            return;
        }
        while(currNode.next.next != null){
            currNode = currNode.next;
        }
        currNode.next = null;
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
        Node newNode = new Node(data);
        Node currNode = head;
        for(int i = 0;i < pos - 1;i++){
            if(currNode == null){
                System.out.println("Invalid position");
                return;
            }
            currNode = currNode.next;
        }
        if(currNode == null){
            System.out.println("Invalid position");
            return;
        }
        newNode.next = currNode.next;
        currNode.next = newNode;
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
            if(currNode == null || currNode.next == null){
                System.out.println("Invalid Position...");
                return;
            }
            currNode = currNode.next;
        }
        currNode.next = currNode.next.next;
    }
    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }
    public void Reverse(){
        if(head == null || head.next == null){
            return;
        }
        Node prev = null;
        Node current = head;
        while(current != null){
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    public void ReverseMiddle(){
        if(head == null || head.next == null || head.next.next == null){
            return;
        }
        Node first = head;
        Node last = head;
        while(last.next != null){
            last = last.next;
        }
        if(first == last){
            return;
        }
        Node prev = null;
        Node current = head.next;
        while(current != last){
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        first.next.next = last;
        first.next = prev;
    }
    public void ReverseAdjacent(){
        if(head == null || head.next == null){
            return;
        }
        Node prev = null;
        Node currNode = head;
        head = head.next;
        while(currNode != null && currNode.next != null){
            Node next = currNode.next;
            Node nextPair = next.next;
            next.next = currNode;
            currNode.next = nextPair;
            if(prev != null){
                prev.next = next;
            }
            prev = currNode;
            currNode = nextPair;
        }
    }
    public void DeleteLast(int pos){
        if(head == null){
            System.out.println("The List is Empty...");
            return;
        }
        if(pos == 0){
            removeLast();
            return;
        }
        int size = 0;
        Node currNode = head;
        while(currNode != null){
            currNode = currNode.next;
            size++;
        }
        if(pos < 0 && pos >= size){
            System.out.println("Invalid Position");
            return;
        }
        if(pos == size - 1){
            head = head.next;
            return;
        }
        int steps = size - pos - 1;
        currNode = head;
        for(int i = 0;i < steps;i++){
            currNode = currNode.next;
        }
        currNode.next = currNode.next.next;
    }
    public static void main(String[] args) {
        LL1 m = new LL1();
        m.addFirst(1);
        m.addFirst(2);
        m.addFirst(3);
        m.addFirst(4);
        m.printList();
        m.ReverseAdjacent();
        m.printList();
        m.DeleteLast(1);
        m.printList();
    }
}