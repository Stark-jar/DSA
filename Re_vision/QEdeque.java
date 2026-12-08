public class QEdeque {
    int size;
    int front;
    int rear;
    int[] queue;

    QEdeque(int size){
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    //inserting from front
    public void insertFront(int value){
        if((front == 0 && rear == size-1)||front == rear+1){
            System.out.println("Queue is overflow");
            return;
        }
        //check Queue is underflow
        if(front == -1){
            front = rear = 0;
        }
        //check circular movment
        else if(front == 0){
            front = size-1;
        }else{
            //move front
            front--;
        }
            queue[front] = value;
        
    }

    //Inserting from Rear
    public void insertRear(int value){
        //check DEquee is overflow
        if((front == 0 && rear == size-1) || front == rear+1){
            System.out.println("DEqueue is Overflow");
            return;

        }
         if(rear == -1){
            rear = front = 0; //check Que is empty

        }else if(rear == size-1){ //check circular movment
            rear = 0;

        }else{

            rear++;
        }

        queue[rear] = value;
    }

    //Deleting from Rear

    public int deleteRear(){
        if(rear == -1){
            System.out.println("Queue is underflow");
            return -1;
        }
        int value = queue[rear];
        //check if there single element
        if(front == rear){
            front = rear = -1;
        }
        //check circular movment
        else if(rear == 0){
            rear = size-1;

        }else{
            rear--;
        }
        
        return value;
    }

    //Delete or Deque from front

    public int deletefront(){
        //check is it underflow
        if(front == -1){
            System.out.println("Queue is underflow");
            return -1;
        }
        int value = queue[front];
        
        //check if its single elements
        if(front == rear){
            front = rear = -1;
        }
        //circualar checks
        else if(front == size-1){
            front = 0;
        }else{
            front++;
        }
        return  value;

    }

    //Display
    public void display(){
        if(front == -1){
            System.out.println("Nothing to display");
            return;
        }
        int i = front;
        System.out.println("Deque");

        while (true) {
            System.out.print(queue[i]+" ");
            if(i == rear){
                break;
            }
            i = (i + 1) % size;
        }
        System.out.println();

    }

    public static void main(String[] args) {
        QEdeque q = new QEdeque(5);

        System.out.println("-------------");
        System.out.println("Initally");
        System.out.println("-------------");
        q.display();
        System.out.println("-------------");
        System.out.println();

        System.out.println("Insert Front");
        q.insertFront(10);
        q.insertFront(20);
        q.insertFront(30);
        q.display();
        System.out.println("-------------");
        System.out.println();

        System.out.println("Insert Rear");
        q.insertRear(100);
        q.insertRear(200);
        q.display();
        System.out.println("-------------");
        System.out.println();

        System.out.println("Deque from front");
        System.out.println("Deleted value: "+q.deletefront());
        System.out.println("----------------");
        q.display();
        System.out.println();

        System.out.println("Deque from Rear");
        System.out.println("Delete value: "+q.deleteRear());
        System.out.println("----------------");
        q.display();
    }
}
