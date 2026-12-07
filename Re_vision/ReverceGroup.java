//package Re_vision;    //1,2,3,4,5  ===>  3,2,1,4,5

public class ReverceGroup {
    public static int[]  reverseGroup(int[] arr){
         
        int k = 2;
        int[] result = new int[arr.length];
        int index = 0;

        for(int i = k; i>=0; i--){
            result[index] = arr[i];
            index++;

        }

        for(int i = k+1; i<arr.length; i++){
            result[index] = arr[i];
            index++;
        }
        return result;
    }


    public static int[] Rev(int[] ar) {
        int K = 2;
        int index2 = 0;
        
        

          // 1 2 3 4 5 6
            while(index2<K){
            int temp = ar[K];
            ar[K] = ar[index2];
            ar[index2] = temp;

            index2++;
            K--;
            
           

        }
    
        
        return  ar;

    }

        

    public static void main(String[] args) {
        int[] arr = {80, 10, 50, 20, 40, 30};
        int[] result = reverseGroup(arr);

        int[] result2 = Rev(arr);
        
        for(int i = 0; i<result.length; i++){
            System.out.println(result[i]);
        }
        System.out.println("");

        for(int i = 0; i<result2.length; i++){
            System.out.print(result2[i]+" ");
        }
    }
}
