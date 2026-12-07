public class QueueStack {
    int size;
    int front;
    int rear;
    int[] queue;

    QueueStack(int size){
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    public boolean isfull(){
        return rear == size-1;
    }
    public boolean isempty(){
        return front == rear;
    }

    public void enqueue(int value){
        if(isfull()){
            System.out.println("Queue is full");
            return;
        }
        rear++;
        queue[rear] = value;
    }
    public int dqueue(){
        if(isempty()){
            System.out.println("Queu is empty");
            return -1;
        }
        front++;
        return queue[front];
    }

    public int first(){
        if(isempty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        return queue[front+1];
    }

    public int last(){
        if(isempty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[rear];
    }

    public void display(){
        if(isempty()){
            System.out.println("Nothing to display");
            return;
        }
        for(int i = front+1; i<=rear; i++){
            System.out.println(queue[i]);
            System.out.println("----------");
        }
    }

    public static void main(String[] args) {
        QueueStack q = new QueueStack(5);

        System.out.println("Intially");
        q.display();
        System.out.println("------------");

        System.out.println("Enqueue");
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        System.out.println("-----------");
        System.out.println("After Enqueue");
        q.display();

        System.out.println("------------");
        System.out.println("After full enqueue");
        q.enqueue(60);

        System.out.println("-----------");
        System.out.println("Dequeue");
        System.out.println("Dequeu Element: "+q.dqueue());
        System.out.println("--------------");
        System.out.println("After Dequeue");
        q.display();

        System.out.println("-----------");
        System.out.println("First Element: "+q.first());
        System.out.println("------------");
        System.out.println("Last Element: "+q.last());
    }

}
