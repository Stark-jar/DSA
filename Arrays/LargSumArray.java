public class LargSumArray {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5};
        int largSum = arr[0];
        int sum = 0;

        for(int i = 0; i<arr.length; i++){
            sum = 0;
            for(int j = i; j<arr.length; j++){
                sum += arr[j];
            if(sum>largSum){
                largSum = sum;
            }
        }
    }
            
        System.out.println("The large Sum is:"+largSum);
        
    
}
}
