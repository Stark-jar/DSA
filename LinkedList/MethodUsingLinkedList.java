public class MethodUsingLinkedList {

    static  class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
        static  Node head = null;

    public static void InsertAtFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;

    }

    public static  void InsertAtEnd(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return ;
        }
        Node current = head;

        while(current.next != null){
            current = current.next;
        }
            current.next = newNode;
        
    }

    public static void InsertAtPostion(int data,int postion){
        Node newNode = new Node(data);

        if(postion == 1){
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;

        for(int i = 1; i<postion-1; i++){
            if(current == null){
                System.out.println("Invalid Postions");
                return;
            }
            current = current.next;
        }

        if(current == null){
            System.out.println("Invalid Postions");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;

    }

    public static void Display(){
        Node current = head;

        while (current != null) {
            System.out.print(current.data+"------->");
            current = current.next;
            
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        InsertAtFirst(10);
        InsertAtFirst(5);
        Display();


        InsertAtEnd(20);
        InsertAtEnd(30);
        InsertAtEnd(40);
        Display();

        InsertAtPostion(25, 4);
        Display();
    }
    
    
}
