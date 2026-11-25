public class Armstrong {
    public static void main(String[] args) {
         int sum = 0;
         int num = 145;
         int orginal = num;
         while (num != 0) {
            int mod = num % 10;
            int cude = mod * mod * mod;
             sum = sum + cude;
            num = num /10;
         }
         if(sum == orginal){
            
         
         System.out.println("The number is Armstrong");
         } else {
            System.out.println("The number is not armstrong");
         }
    }
}
