public class SumLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
     Node head = null;

    public void Display(){
        if(head == null){
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.print(current.data+"-->");
            current = current.next;  
        }
        System.out.println("null");
    }

    public void insertEnd(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }
        
        Node current = head;

        while (current.next != null) {
            current = current.next;
            
        }
        current.next = newNode;

    }

    Node SumNode(SumLinkedList l1,SumLinkedList l2){

        int sum1 = 0;
        int sum2 = 0;
        Node curNode1 = l1.head;
        Node curNode2 = l2.head;

        while (curNode1 != null || curNode2 != null) {
            if(curNode1 != null){
             sum1 = sum1 * 10 + curNode1.data;
            }
            if(curNode2 !=null){
             sum2 = sum2 * 10 + curNode2.data;
            }
        
             curNode1 = curNode1.next;
             curNode2 = curNode2.next;
        }
            
        
        int reverce1 = 0;
        int reverce2 = 0;
        while(sum1 !=0){
            int digi1 = sum1 % 10;
            reverce1 = reverce1 *10 + digi1;
            sum1 = sum1 /10;
        }
        Node head = null;
        Node tail = null;

        while(sum2 !=0){
            int digi1 = sum2 % 10;
            reverce2 = reverce2 *10 + digi1;
            sum2 = sum2 /10;
        }
        int sum = reverce1 + reverce2;
        while (sum != 0) {
            int digit = sum % 10;
            Node newNode = new Node(digit);
            if(head == null){
               head = newNode;
               tail = newNode;
            }else{
                tail.next = newNode;
                tail = newNode;
            }
            sum = sum / 10;
            
        }
        return  head;
    }

    public static void main(String[] args) {
        SumLinkedList list1 = new SumLinkedList();
        SumLinkedList list2 = new SumLinkedList();

        list1.insertEnd(2);
        list1.insertEnd(4);
        list1.insertEnd(3);
        list1.Display();

        list2.insertEnd(5);
        list2.insertEnd(6);
        list2.insertEnd(4);
        list2.Display();

        System.out.println(list1.SumNode(list1, list2));
        
    }
    
}
