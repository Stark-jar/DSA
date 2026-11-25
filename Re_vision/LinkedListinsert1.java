public class LinkedListinsert1 {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static Node head = null;

    public static void insert(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node current = head;

        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
        
    }

    public static void Display(){
        if(head == null){
            System.out.println("Empty");
            return;
        }
        Node current = head;

        while(current != null){
            System.out.print(current.data+"-->");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Display();
        insert(10);
        Display();
        insert(20);
        Display();
    }
}
