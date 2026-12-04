public class SumOfDigit {
    public static int DigitSum(int n){  //123
        if(n == 0){
            return 0;
        }
    
        int sum = (n % 10) + DigitSum(n / 10);
        return sum;

    }

    public static void main(String[] args) {
        System.out.println(DigitSum(123));
    }

}
