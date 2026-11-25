//Checking given array is sorted or not sorted
public class CheckSorted {
    public static void main(String[] args) {
        int[] arr={1,2,3,10,5,6};
        boolean sorted=true;
        
        for(int i=1; i<arr.length; i++){
            if(arr[i]<arr[i-1]){
                sorted=false;
                break;      
    }
}
    if(sorted==true){
        System.out.println("The Given array is Sorted");
    } else{
        System.out.println("The Array is not Sorted");
    }
    
}
}