public class DeletElement {
    
    public static void DeleteElementAtStart(int arr[]){
        for(int i = 0 ; i<arr.length-1; i++){
            arr[i] = arr[i+1];
            
        }
        arr[arr.length-1] = 0;
        for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i]+" ");

        }
        System.out.println();
    }

    public static void  DeletElementAtAnyPostion(int[] arr,int postion){
        
        for(int i = postion; i<arr.length-1; i++){
            arr[i] = arr[i+1];
        }

        arr[arr.length-1] = 0;
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    

    }

    public static void DeletElementAtEnd(int[] arr){

        arr[arr.length-1] = 0;
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");

        }
    }
  


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
      //  DeleteElementAtStart(arr);

      //  DeletElementAtAnyPostion(arr, 2);

      DeletElementAtEnd(arr);
    }
    
}
