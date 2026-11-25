//Checking the The Give number is prime or not
public class primeNumber {
    public static void main(String[] args) {
     /*    int num=4;
        int count=0;
        for(int i=1; i<=num; i++){
            if(num % i==0){
                count++;
            }
        }
        if (count==2){
            System.out.println("The Given number is Prime number");
        } else {
            System.out.println("The Give number is not prime");
        }
        //Here We Checking in give array how much prime numbers are present
        int [] arr={1,2,3,4,5,6,7};
        for(int i=0; i<arr.length; i++){
            int amount=0;
            for(int j=1; j<=arr[i]; j++){
                if(arr[i]%j==0){
                    amount++;
                }
            }
        
        if(amount==2){

          System.out.println(arr[i]);
            
    }

    } */

    int n1 = 1;
    int n2 = 10;
    int count = 0;
    for(int i = n1; i<=n2; i++){
        for(int j=1; j<=i; j++){
            if(i % j==0){
                count++;
            }
        }
        
        if(count == 2){
            System.out.println(i);
        }
    }
}
}
    

