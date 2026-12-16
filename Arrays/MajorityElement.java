public class MajorityElement {
    public static int majorityElement(int[] nums) {
        int maxCount = 0;
        int maj = 0;

        for(int i = 0; i<nums.length; i++){
            int count = 0;
            for(int j = 0; j<nums.length; j++){
                if(nums[i] == nums[j]){
                    count++;
                }
            }
            if (count > maxCount) {
            maxCount = count;
            maj = nums[i];
           }
        }
            
            
    
        return maj; 
        
    }

    public static void main(String[] args) {
        int nums[] = {6,5,5};
        System.out.println(majorityElement(nums));

    }
}
