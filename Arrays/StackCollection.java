import java.util.*;
public class StackCollection {

    public static int[] evenOddPaid(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[arr.length];
        
        for(int i = 0; i<arr.length; i++){
            if(arr[i] % 2 == 0){
                stack.push(arr[i]);
            }else if (arr[i] % 2 != 0) {
               result[i] = arr[i];
                if(stack.isEmpty()){
                    return new int[]{};
                }else{
                    int pop = stack.pop();
                    result[i] = pop;
                }
                
            }
        }

        return new int[]{stack.peek()};
    }

    public static void main(String[] args) {
        int[] arr = {2,4,3,6,9,8,7,10};
        int[] result = evenOddPaid(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
