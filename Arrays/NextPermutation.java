public class NextPermutation {
    
    public static void Nextper(int[] nums){
        int right = nums.length-1;
        int lastElement = nums.length-1;

        while(right>0 && nums[right-1]>=nums[right]){
            right--;

        }
        if(right == 0){
            Reverce(nums, 0, nums.length-1);
            return;
        }
        int pivote = right-1;
        while(nums[lastElement]<=nums[pivote]){
            lastElement--;
        }
        int temp = nums[lastElement];
        nums[lastElement]= nums[pivote];
        nums[pivote] = temp;

        int low = right;
        int high = nums.length-1;
        while(low<high){
            int tem = nums[low];
            nums[low] = nums[high];
            nums[high] = tem;
            low++;
            high--;
        }



        

         for(int i = 0; i<nums.length; i++){
            System.out.print(nums[i]+" ");
        }
    }

    public static void Reverce(int[] nums,int low,int high){
        while (low<high) {
            int tem = nums[low];
            nums[low] = nums[high];
            nums[high] = tem;
            low++;
            high--;
        }    
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 4, 3, 2};
        Nextper(nums);
    }
}
