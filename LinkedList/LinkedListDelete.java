public class LinkedListDelete {
    static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
        static Node head = null;

    public static void Display(){ //Display the All Nodes
        if(head == null){
            return ;
        }
        Node current = head;

        while(current != null){
            System.out.print(current.data+"-->");
            current = current.next;
        }
        System.out.println("null");
    }
    

    public static void InsertAtFirst(int data){ // Insert at first evrytime inser at end
        Node newnNode = new Node(data);
        newnNode.next = head;
        head = newnNode;
    }

    public static void DeleteAtFirst(){
        if(head == null){
            System.out.println("Head is null");
            return;
        } else {
            head = head.next; //head = head.next;
        }
    }

    public static  void DeleteAtEnd(){
        if(head == null){
            System.out.println("Empty Linked List");
            return ;
        }
        if(head.next == null){
            head = null;
            return ;
        }
        Node current = head;

        while(current.next.next != null){  
            current = current.next;
        }
        current.next = null;
    }

    public static void DeleteAtPostion(int postion){
        if(head == null){
            System.out.println("Empty Linked List");
            return;
        }
        if(postion == 1){
            head = head.next;
            return;
        }
        Node current = head;
        for(int i = 1; i<postion-1; i++){   
            if(current == null){
                System.out.println("Invalid Postion");
                return;
            }
            current = current.next;
        }

            if(current == null){
                System.out.println("Invalid Postion");
            }
            current.next= current.next.next;
            
        
    }

    public static void main(String[] args) {
        InsertAtFirst(100);
        InsertAtFirst(200);
        InsertAtFirst(300);
        InsertAtFirst(400);
        InsertAtFirst(500);
        InsertAtFirst(600);
       

        Display();
        System.out.println("After Dletion at first");
        DeleteAtFirst();
        Display();

        System.out.println();
        
        System.out.println("Current Nodes");
        Display();
        System.out.println("After Deletion at end");
        DeleteAtEnd();
        Display();

        System.out.println();

        System.out.println("Current Nodes");
        Display();
        System.out.println("After Delet at postion");
        DeleteAtPostion(2);
        Display();
        




    }
    
}
