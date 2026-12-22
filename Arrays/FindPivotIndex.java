public class FindPivotIndex {

    public static int IndexPivote(int[] nums){   //1,7,3,6,5,6
        int Rsum = 0;
        int Lsum = 0;

        for(int i = 0; i<nums.length; i++){
            int left = 0;
            int right = i+1;
          while (left<i) { 
            Lsum = Lsum+nums[left];
            left++;
          }
          while (right<nums.length) {
            Rsum = Rsum+nums[right];
            right++;
          }
          if(Lsum == Rsum){
            return i;
          }else{
            Lsum = 0;
            Rsum = 0;
          }
        }   

        return -1;
    }

    public static void main(String[] args) {
       // int[] nums = {1,7,3,6,5,6};
        int[] nums = {1,2,3};
        System.out.println(IndexPivote(nums));
    }
    
}
