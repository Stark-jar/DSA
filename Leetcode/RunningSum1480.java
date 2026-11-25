class RunningSum1480 {
    public static int[] RunningSum(int[] arr){
        int[] ans = new int[arr.length];

        for(int i = 0; i<arr.length; i++){
            int sum = 0;
            for(int j = 0; j<=i; j++){
                sum +=arr[j];
            }
                ans[i] = sum;
            
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] result = RunningSum(arr);
        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
    }
}