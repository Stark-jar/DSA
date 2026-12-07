//package Re_vision;

public class BInary_Search {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5,6,7};
        int key = 3;
        int low = 0;
        int heigh = arr.length-1;
        

        while(low<=heigh){
            int mid = low + (heigh-low)/2;
            if(arr[mid]==key){
              System.out.println("the key is present at index:"+mid);
              return ;
            }
            if(arr[mid]<key){
                low = mid + 1;
            } else {
                heigh = mid - 1;
            }
        }
        System.out.println("Key not found");
    }
    
}
