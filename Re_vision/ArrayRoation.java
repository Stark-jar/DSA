//package Re_vision;

public class ArrayRoation {
    public static int ArrayRoatet(int[] arr,int target){
    int k = 3;

    k = k % arr.length;
    
    int[] result = new int[arr.length];

    

    for(int i = 0; i<arr.length; i++){
        result[i] = arr[(i+k)%arr.length];
    }

     for(int i = 0; i<result.length; i++ ){

        if(result[i] == target)
            return i;
     }
     return 0;
    
  }

  public static void main(String[] args) {
    int[] arr ={1,2,3,4,5,6};
    int target = 1;
    int result = ArrayRoatet(arr,target);

   /*  for(int i = 0; i<result.length; i++){
        System.out.println(result[i]);
    } */
   System.out.println(result);
  }


    
}
