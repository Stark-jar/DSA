public class QuickSort {
    public static int Partion(int arr[],int low,int high){
           int pivote = arr[low];
           int i = low;
           int j = high;

           while(i<j){
             while(i<=high && arr[i]<=pivote){
             i++;
             }
             while (j>low && arr[j]>pivote) {
              j--;
            
             }
             if(i<j){
             int temp = arr[i];
             arr[i] = arr[j];
             arr[j] = temp;
            }

           }
           int temp = arr[low];
           arr[low] = arr[j];
           arr[j] = temp;

           return j;
    }

    public static void Quick(int[] arr,int low,int high){
        if(low<high){
            int pivoteIndex = Partion(arr, low, high);

            Partion(arr,low, pivoteIndex-1);
            Partion(arr, pivoteIndex+1, high);

        }
    }

    public static void main(String[] args) {
        int[] arr = {30,40,20,50};
        Quick(arr,0,arr.length-1);

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]+" ");
        }

    }
}
