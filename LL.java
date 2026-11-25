public class LL {
    class Node {
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
        }
    }
    // add first node
    public void addNode(Sting data){
        Node newNode = new Node(data);
        (if head == null) {
           head = newNode;
           return;
        }
        newNode.next = head;
        head = newNode;
    }
    public static void main(String[] args){
        LL list = new LL();

    }
    
}
