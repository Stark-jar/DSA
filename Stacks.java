public class Stacks {
    int[] arr = new int[10];
        int top = -1;

        void push(int x){
            if(top == arr.length-1){
                System.out.println("Stack is overflow");
            } else {
                top++;
                arr[top]=x;
                System.out.println(x+"This value pushed in Stack");
            }
        }
        void pop(){
            if(top == -1){
                System.out.println("Stack is Underflow");
            } else {
                System.out.println(arr[top]+"poed from stack");
                top--;

            }
        }
        void display () {
            if(top == -1){
                System.out.println("Stack is empty");
            } else {
            for(int i = top; i>=0; i--){
                System.out.println(arr[i]);

            }
        }
        }

    public static void main(String[] args) {
        Stacks s = new Stacks();
        s.push(5);
        s.push(10);
        s.push(12);
        s.push(6);
        s.push(15);
        s.push(16);
        s.display();
        s.pop();
        s.display();
        

    
    }
}
