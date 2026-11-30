public class MeadianTwoArray {
    public static void Meadian(int[] num1,int[] num2){
        int[] result = new int[num1.length+num2.length];
        int index = 0;

        double meadian = 0;

        for(int i = 0; i<num1.length;i++){
           result[index] = num1[i];
           index++;
           
        }
        for(int i = 0; i<num2.length;i++){
           result[index] = num2[i];
           index++;
           
        }
        int n = result.length;
        if(n % 2 == 0){
            meadian = (result[n / 2 -1] + result[n/2]) / 2.0;
        } else{
            meadian = result[n / 2];
 
            
        }
        System.out.println(meadian);




        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] num1 = {1,2,3,4};
        int[] num2 = {5,6,7,8};

        Meadian(num1, num2);
    }
}
