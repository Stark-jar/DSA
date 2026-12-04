public class MinSubArray {

    public static int subArray(int[] arr,int target){ //2,3,1,2,4,3 target = 7
        int sum = 0;
        int left = 0;
        int right = 0;
        int length = 0;
        int minlength = Integer.MAX_VALUE;

        while (right <arr.length) {
            
            sum += arr[right];
            right++;

            while (sum >= target) {
                length = right - left;
                minlength = Math.min(minlength,length);
                sum -= arr[left];
                left++;

                
            }
            
        }
        return minlength;
            

    }

    public static void main(String[] args) {
        int[] arr = {2,3,1,2,4,3};
        System.out.println(subArray(arr, 7));
    }
    
}
