//Finding the Fibbonacci Serires sum of pervios two numbers
public class Fibbo {
    public static void main(String[] args){
        int n=10;
        int start=0;
        int second=1;
        
        for(int i=0; i<=n; i++ ){
            int next=start+second;
            start=second;
            second=next;
            System.out.println(next);
        }
        
    }
}