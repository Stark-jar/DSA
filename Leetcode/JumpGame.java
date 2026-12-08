public class JumpGame { // jumping game Leetcode 55

    public static boolean canJump(int[] nums){   //[2,3,1,1,4]
        int maxReach = 0;

        int i = 0;
        while (i<nums.length) {
            if(i > maxReach){
                return false;
            }
            maxReach = Math.max(maxReach, i+nums[i]);
            if(maxReach>= nums.length-1){
                return true;
            }
            i++;
            
        }
        return true;
          
    }

    public static void main(String[] args) {
        int[] nums = {2,3,1,1,4};
        //int[] nums = {3,2,1,0,4};
        System.out.println(canJump(nums));
    }
    
}
