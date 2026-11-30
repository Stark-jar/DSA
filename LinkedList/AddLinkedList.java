import java.util.List;

public class AddLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    Node head = null;

    void Display(){
        Node current = head;

        while (current != null) {
            System.out.print(current.data+"------->");
            current = current.next;
            
        }
        System.out.println("null");
    }

    void InsertAtEnd(int data){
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

    void addTwoNodes(AddLinkedList list1,AddLinkedList list2){
        
        if(list1.head == null){
            return;
        }
        if(list2.head == null){
            return;
        }

        Node current1 = list1.head;
        Node current2 = list2.head;
        int sum  = 0;
        head =null;
        Node tail = null;
        
        

        while (current1 != null && current2 != null ) {
            sum = current1.data+current2.data;
            Node newNode = new Node(sum);
            if(head == null){
                head = newNode;
                tail = newNode;
            } else{
                tail.next = newNode;
                tail = newNode;
            }
            
            current1 = current1.next;
            current2 = current2.next;
            
    
        }
        
    



    }

    public static void main(String[] args) {
        AddLinkedList list1 = new AddLinkedList();
        AddLinkedList list2 = new AddLinkedList();
        AddLinkedList sum = new AddLinkedList();

        list1.InsertAtEnd(10);
        list1.InsertAtEnd(20);
        list1.InsertAtEnd(30);

        list2.InsertAtEnd(10);
        list2.InsertAtEnd(20);
        list2.InsertAtEnd(30);

        sum.addTwoNodes(list1, list2);
       sum.Display();


        
    }
    
}
