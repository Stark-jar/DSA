import java.util.*;

public class IsDuplicateHashSet {

    public static boolean IsDuplicate(int[] arr){
        HashSet<Integer> set = new HashSet<>();

        

        for(int right = 0; right<arr.length; right++){
            if(set.contains(arr[right])){
                return true;
            }
            set.add(arr[right]);
        }
    return false;

   }
   public static void main(String[] args) {
    int[] arr = {1,2,1,3,4,5,4,4};
    boolean result = IsDuplicate(arr);
    System.out.println(result);

   }
}