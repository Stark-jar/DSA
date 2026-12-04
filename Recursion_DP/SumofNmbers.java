public class SumofNmbers {
    public static int Sum(int n){
        if(n==0){
            return n;
        }
        int sum = n+Sum(n-1);

        return sum;


    }
    public static void main(String[] args) {
      System.out.println(Sum(2));
    }
}
