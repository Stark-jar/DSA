public class ShiftZeros {
    public static int[] ShiftZeroLast(int[] arr){
        int index = 0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                arr[index] = arr[i];
                index++;
                
            }
        }
        while(index<arr.length){  // remaining place we add zeros
            arr[index] = 0;
            index++;
        } 
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {1,0,2,3,0,4};
        int[] result = ShiftZeroLast(arr);

        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
    }
}
