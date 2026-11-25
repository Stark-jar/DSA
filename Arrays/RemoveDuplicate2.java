public class RemoveDuplicate2 {
    public static int RemoveElement(int[] arr,int key){
        int index = 0;
        for(int i = 0; i<arr.length-1; i++){
                if(key != arr[i]){
                    arr[index]=arr[i];
                    index++;
                }
        }
        for(int i = 0; i<index; i++){
            System.out.print(arr[i]+" ");
        }
        return index;
    }

    public static void DeleteDuplicateElements(int [] arr){  // here we delete duplicate elements 
             int index = 0;                                                //like {1,2,3,1,5,5,6,7,6}
        for(int i = 0; i<arr.length; i++){
            boolean duplicate = false;
            for(int j = 0; j<index; j++){
                if(arr[i] == arr[j]){
                duplicate =true;
                break;
                }
                
 
            }

            if(!duplicate){
                arr[index] = arr[i];
                index++;
            }
        }
        for(int i = 0; i<index; i++ ){
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) {
        int[]  arr = {1,2,3,1,5,5,6,7,6};
     //   int result = RemoveElement(arr, 3);
     //   System.out.println(result);

     DeleteDuplicateElements(arr);
    }
}
