import java.lang.reflect.Array;

public class MoveZeroLast {
    public static int[] MoveZero(int[] arr){
        int index = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] !=0){
                arr[index] = arr[i];
                index++;
              
            }
        }
        for(int i = index; i<arr.length; i++){
            arr[index] = 0;
            index++;
        }
        return  arr;
    }

    public static void main(String[] args) {
        int[] arr = {1,0,5,6,0,8,0};
        int[] result = MoveZero(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.print(result[i]+" ");
        }
    }
}
