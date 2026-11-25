public class HigestAltitude { //1732 find Higest Altitude
    public static int HighAlti(int[] nums){
        int startAlti = 0;
        int maxAlti = 0;

        for(int i = 0; i<nums.length; i++){
            startAlti = startAlti +nums[i];

            if(startAlti>maxAlti){
                maxAlti = startAlti;
            }
        }

        return maxAlti;

    }

    public static void main(String[] args) {
        int[] nums = {-5,1,5,0,-7};
        int result = HighAlti(nums);

            System.out.print(result);
        
    }
}
