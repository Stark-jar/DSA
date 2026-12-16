import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class LongestIncresingSub {
    public static int Subsequence(int[] nums){ //Leet Code No 300 Longest Increasing Subsequences
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);

        for(int i = 0; i<nums.length; i++){
            for(int j = 0; j<i; j++){
                if(nums[j]<nums[i]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }

            }
            
        }
        int max = 0;
         for(int i = 0; i<dp.length; i++){
            max = Math.max(max, dp[i]);
         }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,0,3,2,3};
        System.out.println(Subsequence(nums));
    }
}
