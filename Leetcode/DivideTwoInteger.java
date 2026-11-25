public class DivideTwoInteger {
    public static int DivideTwo(int divended,int divisor){
        int count = 0;

        while(divended>=divisor){
            divended = divended - divisor;
            count++; 

        }
        return count;
    }

    public static void main(String[] args) {
        
        int result = DivideTwo(10, 2);
        System.out.println(result);
    }
}
