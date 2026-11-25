//here we merging two arrays after marge we sorted it
public class TwoSorted {
    public static void main(String[] args) {
        int[] num1 = {1,2,3,4,5};
        int[] num2 = {10,9,8,7,6};
        int sum = num1.length + num2.length;
        int[] total = new int[sum];
        for(int i = 0; i<num1.length; i++){
            total[i] = num1[i];
        }
        for(int i = 0 ; i<num2.length; i++){
            total[num1.length+i] = num2[i];
        }
        for(int i=0; i<total.length-1; i++){
         for(int j = i+1; j<total.length; j++){
            if(total[i]>total[j]){
                int temp = total[i];
                total[i] = total[j];
                total[j] = temp;
            }
         }
        }
        for(int i = 0; i<total.length; i++){
            System.out.println(total[i]);
        }
    }
    
}
