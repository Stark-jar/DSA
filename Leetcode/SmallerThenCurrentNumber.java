public class SmallerThenCurrentNumber { // 1365 count how much numbers are smaller then current number
     public static int[] CountSmaller(int[] arr){
        int[] result = new int[arr.length];
        int index = 0;
        for(int i = 0; i<arr.length; i++){
            int count = 0;

            for(int j = 0; j<arr.length; j++){
                if(arr[i]>arr[j]){
                    count++;
                
            }
        }
            result[index] = count;
            index++;

        
        }
        return result;
     }

     public static void main(String[] args) {
        int[] arr = {8,1,2,2,3};

        int[] result = CountSmaller(arr);

        for(int i = 0; i<arr.length; i++){
            System.out.print(result[i]+" ");
        }
     }
}
