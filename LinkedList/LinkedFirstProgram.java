public class LinkedFirstProgram {

    static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        Node SecondNode = new Node(20);
        Node ThirdNode = new Node(30);
        Node fourthNode  = new Node(40);

        head.next = SecondNode;
        SecondNode.next = ThirdNode;
        ThirdNode.next = fourthNode;

        //Inserting Node in First

        Node newNode = new Node(50);

        newNode.next = head;
        head = newNode;

        //inserting End Node


        Node fifthNode = new Node(60);

        Node current = head;
        

        current = current.next;
        current = current.next;


        //inserting Middle in node

        Node midNode = new Node(70);
        midNode.next = current.next;

        current.next = midNode;

        

        while (current.next != null) {
           // System.out.print(current.data+"-->");
            current = current.next;   
        }
        
         //here adding new Node at last
         current.next = fifthNode;
         current = head;
        
         while (current != null) {
            System.out.print(current.data+"-->");
            current = current.next;
            
         }
         System.out.println("null");
    }
}