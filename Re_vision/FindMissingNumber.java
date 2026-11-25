public class FindMissingNumber {
    public static int FindNumber(int[] arr){
        int n = arr.length;
        int expectedSum = n*(n+1) / 2;
        int sum = 0;

        for(int i = 0; i<arr.length; i++){
            sum += arr[i];
        }
        int MissNUmber =  expectedSum - sum;

        return MissNUmber;
    }

    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
        int result = FindNumber(arr);
        System.out.println(result);
    }
}
