public class ArrayRoatations2 {
    
    public static int[] leftBYRoatation(int[] arr){
        int k = 2;

        int[] result = new int[arr.length];

        for(int i = 0; i<arr.length; i++){
            result[i] = arr[(i+k)%arr.length];
        }

        return result;
    }


    public static int[] RightByRoation(int[] arr){
        int k = 2;
        int[] result = new int[arr.length];

        for(int i = 0; i<arr.length; i++){
            result[(i+2)%arr.length] = arr[i];
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+",");
        }
        System.out.println();
        int[] result = leftBYRoatation(arr);

        System.out.println("LEFT SHif");
        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+",");
        }
        System.out.println();

        int[] result2 = RightByRoation(arr);
        System.out.println("RIGHT SHIFT");

        for(int i = 0; i<result2.length; i++){
            System.out.print(result2[i]+",");
        }
    }
}
