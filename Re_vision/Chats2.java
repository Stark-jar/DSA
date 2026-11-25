public class Chats2 {
    public static int[] MoveNegativeLeft(int[] arr){ //Move negative numbers last
        int index = 0;
        int[] result = new int[arr.length];
        for(int i = 0; i<arr.length; i++){
            if(arr[i]<0){
                result[index] = arr[i];
                index++;
                
                
            }
    
        }
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>=0){
                result[index] = arr[i];
                index++;
            }
        } 

        return result;

    }

    public static void NonRepatingword(String s){
        for(int i = 0; i<s.length(); i++){
            int count = 0;
            for(int j = 0; j<s.length(); j++){
                if(s.charAt(i) == s.charAt(j)){
                    count++;
                }
            }
            if(count == 1){
                System.out.println(s.charAt(i));
                break;
            }
        }
    }

    public static int longConsective(int[] arr){
        int maxLenght = 0;
        int count = 1;
        

        for(int i = 0; i<arr.length-1; i++){
            if(arr[i] + 1 == arr[i+1]){
                count++;
                
            } else {
                count = 1;

            }
            if(count > maxLenght){
                maxLenght = count;
            }
            
        }
        return maxLenght;
    }

    public static void main(String[] args) {
        int[] arr = {2, -3, 4, -1, 0, -5};
        int[] result = MoveNegativeLeft(arr);
        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
        System.out.println();

        String s = "aabbcde";
        NonRepatingword(s);

        //int[] ar = {1, 2, 3, 5, 6, 7, 8, 2};
        int[] ar = {1,3,5,4,7};
        int resul = longConsective(ar);
        System.out.println(resul);
    }
}
