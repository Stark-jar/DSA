//Revercing array 
public class ReverceArray{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        System.out.println("the reverse array");
        for(int i=arr.length-1; i>=0; i--){
            System.out.println(arr[i]);
        }
    }
}