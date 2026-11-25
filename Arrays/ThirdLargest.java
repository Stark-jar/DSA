import java.util.stream.Gatherer.Integrator;

public class ThirdLargest {
    public static int ThirdLarg(int[] arr){
        int first = Integer.MIN_VALUE;
        int Second = Integer.MIN_VALUE;
        int Third = Integer.MIN_VALUE;

        for(int i = 0; i<arr.length; i++){
            if(arr[i]>first){
                Third =Second;
                Second = first;
                first = arr[i];
            }
            else if(arr[i]>Second && first != arr[i]){
                Third = Second;
                Second = arr[i];
            }
            else if(arr[i]>Third && Second != arr[i]  && first != arr[i]){
                Third = arr[i];
            }
        }
        return Third;
    }
    public static void main(String[] args) {
        int[] arr = {10,15,20,4,3};
        int result = ThirdLarg(arr);
        System.out.println(result);
    }
}
