import java.util.Arrays;
import java.util.HashSet;

public class chats4 {
    public static boolean validAnagram(String s,String t){
        boolean isAnagram = false;

        if(s.length() != t.length()){
            return isAnagram;
        } else {
            char[] ch1 = s.toCharArray();
            char[] ch2 = t.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);

            if(Arrays.equals(ch1, ch2)){
                isAnagram = true;
                
            }
        }
        return isAnagram;
    }


    //Using hashSet

    public static boolean isContainDuplicate(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        boolean isDuplicate = false;

        for(int i = 0; i<nums.length; i++){
            if(set.contains(nums[i])){
                isDuplicate = true;
            }
        
        set.add(nums[i]);
        }
        return  isDuplicate;
    }

    public static int StockSell(int[] arr){
        int minPrice = arr[0];
        int maxProfit = 0;

        for(int i = 1; i<arr.length; i++){
            if(arr[i]<minPrice){
                minPrice = arr[i];
            }
            int currentprofit = arr[i] - minPrice;

            if(currentprofit>maxProfit){
                maxProfit = currentprofit;
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        boolean result = validAnagram(s, t);
        System.out.println(result);

        int[] nums = {1,2,1,3,4,5};
        boolean result2 = isContainDuplicate(nums);
        System.out.println(result2);
    }
}
