import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {
    public static  List<String> summaryRanges(int[] nums) {       //[0,1,2,4,5,7]  0,2,3,4,6,8,9
        
     List<String> list = new ArrayList<>();

    int j = 0;
    int i = 0;

    while (j<nums.length) {
        i = j;
        while (j<nums.length-1 && nums[j]+1 == nums[j+1]) {
            j++;
            
            
        }
        if(i == j){
            list.add(Integer.toString(nums[i]));
        }else{
            list.add(nums[i]+"->"+nums[j]);
        }
        j++;
        
        
    }

    

     return list;
        
    }

    public static void main(String[] args) {
        //int[] nums = {0,1,2,4,5,7};
        int[] nums = {0,2,3,4,6,8,9};

        List<String> result = summaryRanges(nums);
        System.out.println(result);
    }
}
