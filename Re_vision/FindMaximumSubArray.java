public class FindMaximumSubArray {
    public static  int MaximumSubSum(int[] arr){
        int currentSum = 0;
        int MaxSum = Integer.MIN_VALUE;

        for(int i = 0; i<arr.length; i++){
            currentSum += arr[i];

            if(currentSum>MaxSum){
                MaxSum =currentSum;
            }
            if(currentSum <= 0){
                currentSum = 0;
            }
        }
        return  MaxSum;

    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1};
        int result = MaximumSubSum(arr);
        System.out.println(result);
    }
}
