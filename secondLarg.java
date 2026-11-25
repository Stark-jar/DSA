public class secondLarg {
    public static void main(String[] args){
        int[] arr={20,35,60,70,50,80,90};
        int largest=arr[0];
        int secondlargest=arr[0];
        for(int i=1; i<arr.length; i++){
          if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
           } 
           else if(arr[i]>secondlargest && arr[i]!=largest){
               secondlargest=arr[i];
            }
        }
    

        System.out.println("The second largest number in Array"+secondlargest);
    }
}
