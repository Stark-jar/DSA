public class SubArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int k = 2;
        int total = 9;
        int sum = 0;
         int [] result = new int[k];

         for(int i= 0; i<k; i++){
            sum = sum+arr[i];
         }
         if(sum == total) {

           for(int j = 0; j<k; j++){
              result[j]=arr[j];
           }
            
         } else {
        for(int i=k; i<arr.length; i++){
            sum = sum - arr[i-k]+arr[i];

            if(sum==total) {
                for(int j=0; j<k; j++){
                    result[j] = arr[i-k+1+j];
                }
                break;
            }
        }
    }
        for(int i = 0; i<result.length; i++){
            System.out.println(result[i]);
        }
    }
}
