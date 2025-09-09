class Node {
    private String data;
    public Node next;

    // Constructor that accepts a String parameter
    public Node(String data) {
        this.data = data;
        this.next = null;
    }

    // public getData that returns String data
    public String getData() {
        return data;
    }

    // public setData that sets String data
    public void setData(String data) {
        this.data = data;
    }
}

public class MyLinkedList {
    // Declare a private Node variable named head
    private Node head;
    // Declare a private int variable named size
    private int size;

    public MyLinkedList() {
        // Initialize head = null and size = 0
        this.head = null;
        this.size = 0;
    }

    public void add(String value) {
        // Create a new node
        Node newNode = new Node(value);
        // If head == null, assign it as head
        if (head == null) {
            head = newNode;
        } else {
            // Else, traverse to the end and link the new node
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        // Increase size
        size++;
    }

    public void display() {
        // Traverse from head to null
        Node current = head;
        int count = 1;
        while (current != null) {
            // Print each node's data in vertical format
            System.out.println("Node #" + count + ": " + current.getData());
            current = current.next;
            count++;
        }
    }

    public void remove(String value) {
        // Remove the first node that matches the value
        if (head == null) return;
        if (head.getData().equals(value)) {
            head = head.next;
            size--;
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.getData().equals(value)) {
                current.next = current.next.next;
                size--;
                return;
            }
            current = current.next;
        }
        // Adjust links so the list remains connected
        // Decrease size if removed
    }

    public void modify(String oldValue, String newValue) {
        // Traverse the list to find the node
        Node current = this.head;
        while (current != null) {
            if (current.getData().equals(oldValue)) {
                // replace the value
                current.setData(newValue);
                return;
            }
            current = current.next;
        }
    }

    public static void main(String[] args) {
        // Create an object of MyLinkedList
        MyLinkedList list = new MyLinkedList();
        // Add 3 names into the list
        list.add("Juan");
        list.add("Maria");
        list.add("Pedro");
        // Display all nodes
        list.display();
        // Add 1 more name and display again
        list.add("Ana");
        list.display();
        // Modify "Maria" to "Carlos" and display again
        list.modify("Maria", "Carlos");
        list.display();
        // Remove "Juan" and display again
        list.remove("Juan");
        list.display();
    }
}
