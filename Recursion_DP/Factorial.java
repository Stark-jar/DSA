public class Factorial {
    public static int Facto(int n){
        if(n==0){
            return 1;
        }
        int fact = n * Facto(n-1);
        return fact;
    }

    public static void main(String[] args) {
        System.out.println(Facto(3));
    }
}
