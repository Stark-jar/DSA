//here we merge and dicrectly sort
public class TwoArrayMergeSort {
    public static void main(String[] args) {
        int[] num1 = {1,2,3,4,5};
        int[] num2 = {10,9,8,7,6};
        int total = num1.length + num2.length;
        int[] result = new int[total];
        
        int i = 0;
        int j = 0;
        int k = 0;

        while(i<num1.length && j<num2.length){
            if(num1[i]<num2[j]){
                result[k]=num1[i];
                i++;
            }else {
                result[k]=num2[j];
                j++;
            }
            k++;
        }
        while (i<num1.length) {
            result[k]=num1[i];
            i++;
            k++;
            
        }
        while (j<num2.length) {
            result[k]=num2[j];
            j++;
            k++;
            
        }
        for(int n = 0; n<result.length; n++){
            System.out.println(result[n]);
        }
        
        } 
    }    

