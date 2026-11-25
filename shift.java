//here we given arry rearranging like [-1,2,-3,4,-5,6]
public class shift {
    public static void main(String[] args) {
       int[] arr = {1,2,3,4,5,-6,-7,-8,-9,-10};
        int positive = 0 ;
        int negative = 5;
        int total = arr.length;
        int[] result = new int[total];
        
        for(int i = 0; i<arr.length-1; i++){
            result[i] = arr[positive++];
            result[i+1]=arr[negative++];
            i++;
        }
        System.out.print("[");
        for(int k = 0; k<result.length; k++){
            System.out.print(result[k]+",");
        } 
        System.out.print("]");

        
    }
    
}
