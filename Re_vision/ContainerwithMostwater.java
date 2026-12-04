public class ContainerwithMostwater {  //Leetcode 11

    public static int MostWater(int[] nums){ //1,8,6,2,5,4,8,3,7
        int low = 0;
        int high = nums.length-1;
        int max = 0;

        while (low<high) {
            int width = high - low;
            int area = width * Math.min(nums[low],nums[high]);

            if(area>max){
                max = area;
            }
            if(nums[low]<nums[high]){
                low++;
            }else{
                high--;
            }
            
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {1,8,6,2,5,4,8,3,7};
        System.out.println(MostWater(nums));
    }
    
}
