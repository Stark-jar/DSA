class ReverceInteger {

    public static int Reverce(int arr[]){
        
        int sum = arr.length + arr.length;

        int[] result = new int[sum];
        int index = 0;

        for(int i = 0; i<arr.length; i++){
            result[index] = arr[i];
            index++;
        }
         for(int i = 0; i<arr.length; i++){
            int num = arr[i];
            int rev = 0;

            while(num != 0){
                int digit = num % 10;
                rev = rev *10 +digit;
                num = num / 10;
            }
            
            
            result[index] = rev;
             index++;
            
        }
        int count = 0;
        for(int i = 0; i<result.length; i++){
            boolean dulplicate = false;
            for(int j =0; j<i; j++){
                if(result[i] == result[j])
                    dulplicate = true;
            }
        
        if(!dulplicate){
            count++;
        }
    }

        return count;

    
}

    public static void main(String[] args) {
        int [] arr = {1, 13, 10, 12, 31};
        int result = Reverce(arr);
       // for(int i = 0; i<result.length; i++){
            System.out.print(result+" ");
       // }
    }
}