//Int this we are Rmoving the Duplicates Elements From Given Array
public class RemoveDuplicates {
    public static void main(String[] args) {
        
    int[] arr={11,11,12,13,13,14,15,15,16};
    int index=1;
    for(int i=1; i<arr.length; i++ ){
        if(arr[i]!=arr[i-1]){
            arr[index]=arr[i];
            index++;
        }
    }
    for(int i=0; i<index; i++){
        System.out.println(arr[i]);
    }
    }
}
