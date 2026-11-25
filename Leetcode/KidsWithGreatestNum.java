public class KidsWithGreatestNum {
    public  static String[] kidsWithCandies(int[] cand,int extra){
        int max = cand[0];
        String[] result = new String[cand.length];

        for(int i = 1; i<cand.length; i++){
            if(cand[i]>max){
                max =cand[i];
            }
        }

        for(int i = 0; i<cand.length; i++){
            if(cand[i]+extra>=max){
                result[i] = "true";
            }else {
                result[i] = "false";
            }


        }
        return result;

    }
    public static void main(String[] args) {
        int[] arr= {2,3,5,1,3};
        String[] result = kidsWithCandies(arr, 3);
        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
    }
}
