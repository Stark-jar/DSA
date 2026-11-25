//Finding the Grestest number in given array
class largest{
    public static void main(String[] args){
        //int[] arr = {10, 25, 7, 45, 18};
        int[] arr = {-10, -5, -20, -1};
        int largest=arr[0];
        int lowest=arr[0];
        for(int i=0; i<arr.length; i++){
        if(arr[i]>largest){
            largest=arr[i];
        }
        if(arr[i]<lowest){
            lowest=arr[i];
        }
        }
            System.out.println("The Grestest Element is"+largest);
            System.out.println("The Grestest Element is"+lowest);
        
        
        
        
    }
}