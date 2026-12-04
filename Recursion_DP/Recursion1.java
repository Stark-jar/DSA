public class Recursion1 {

    public static void PrintNumberFromLast(int n){
        if(n == 0){
            return;
        }
        
        System.out.println(n);
        PrintNumberFromLast(n-1);
        System.out.println(n);
       // PrintNumberFromLast(n-1);
    }

    public static void main(String[] args) {
        PrintNumberFromLast(5);
    }
}