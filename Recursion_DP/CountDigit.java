public class CountDigit { //Count a digit using Recursion

    public static int DigitCount(int n){ //123
        if(n == 0){
            return 0;
        }

       int digit = 1+ DigitCount(n / 10);
       return digit;

    }
    
    public static void main(String[] args) {
        System.out.println(DigitCount(123));
    }
}
