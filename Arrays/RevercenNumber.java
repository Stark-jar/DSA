//Revercing the given number
class RevercenNumber {
    public static void main(String[] args) {
        int num=123456789;
        int reverse=0;
        int digit;
        while(num>0){
        digit=num%10;
        reverse=reverse*10+digit;
        num=num/10;
    }
    System.out.println("the Reverce the number is"+reverse);
}
    
}
