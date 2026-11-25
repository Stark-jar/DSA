public class ArrayRoation {
    public static int[] ArrayRoatet(int[] arr){  // one bye Rotate bye one
        int first = arr[0];

        for(int i = 0 ; i<arr.length-1; i++){
            arr[i] = arr[i+1];
        }
        arr[arr.length-1] = first;

        return arr;

    }

    public static  int[] ArrayRoatet2(int[] arr){
        if(arr == null || arr.length<2)
            return arr;

        
        int rotate = 2;
        int first = arr[0];
        int second = arr[1];

        for(int i = 0; i<arr.length-2; i++){
            arr[i]= arr[rotate];
            rotate++;
        }
        arr[arr.length-2] = first;
        arr[arr.length-1] = second;

        return arr;

    }





    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
      //  int [] result = ArrayRoatet(arr);

       //for(int i = 0; i<result.length; i++){
      //  System.out.println(result[i]);
      // }

       int [] result2 = ArrayRoatet2(arr);
       for(int i = 0; i<result2.length; i++){
        System.out.print(result2[i]+",");
       }
    }
}
