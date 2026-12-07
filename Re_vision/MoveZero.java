//package Re_vision;

public class MoveZero {
    public static void ZeroMove(int[] arr){
        int index = 0;
        for(int i =0; i<arr.length-1; i++){
            if(arr[i] !=0){
                arr[index] = arr[i];
                index++;
            }
        }

        while(index<arr.length){
           arr[index] =0;
           index++;
        }

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,2,3,0,4,6};
        ZeroMove(arr);
    }
}
