//package Re_vision;

public class BubbleSort {

    public static void Bubble(int arr[]){
        for(int i = 0; i<arr.length-1; i++){
            for(int j = 0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]) {
                 int  temp = arr[j];
                 arr[j] =  arr[j+1];
                 arr[j+1] = temp;
                }
            }
        }
    }

    public static void SelectionSort(int[] arr){
        for(int i = 0; i<arr.length-1; i++){
            int minIndex = i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void PrintArr(int[] arr){
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        int[] arr = {5,6,9,4,2,1};

      //  Bubble(arr);
      //  PrintArr(arr);

      SelectionSort(arr);
      PrintArr(arr);
    }
    
}
