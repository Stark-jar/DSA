//In this code we shifting right zeroos
public class ShiftLeft {
    public static void main(String[] args) {
        int[] arr ={1,0,2,3,0,5,6};
         int total =arr.length;
        int[] result = new int[total];
        int num=0;
        
       /*  for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                result[num] = arr[i];
                num++;
            }
            
        } */
       for(int i = 0; i<arr.length; i++){
        if(arr[i]!=0){
            int temp = arr[i];
            arr[i] = arr[num];
            arr[num] = temp;
        
        num++;
        }
       }
       /*  for(int j=0; j<result.length; j++){
        System.out.println(result[j]);
        } */
       for(int j=0; j<arr.length; j++){
             System.out.println(arr[j]);
       }
       
    }
}
