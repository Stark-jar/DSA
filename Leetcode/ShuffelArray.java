public class ShuffelArray {  // 1470 Shuffle the array like {x1,y1,x2,y2,x3,y3}

    public static int[] Shuffle(int[] arr,int num){
        int[] result = new int[arr.length];
        int index = 0;
        int x1 = 0;
        int y1 = num;

        for(int i = 0; i<arr.length-1; i++){
            result[i] = arr[x1++];
            result[i+1] = arr[y1++];
            i++;
        }

        return result;
    }
    public static void main(String[] args) {
        int[] arr = {2,5,1,3,4,7};
        int[] result = Shuffle(arr, 3);
        for(int i = 0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
    }
    
}
