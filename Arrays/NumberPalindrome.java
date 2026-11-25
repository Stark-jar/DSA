public class NumberPalindrome {
    public static boolean isPalindrome(int x){
        int orginal = x;
        int digit;
        int reverse = 0;
        boolean ispal = false;
        while(x>0){
            digit = x % 10;
            reverse = reverse *10+digit;
            x = x / 10 ;
        }
        if(orginal == reverse) {
             ispal = true;
        }
        return  ispal;
    }
    public static void main(String[] args) {
        int num = 121;
        System.out.println( isPalindrome(num));

    }
}
