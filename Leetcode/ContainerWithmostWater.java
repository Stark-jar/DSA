public class ContainerWithmostWater {  // 11 contain with most water 

    public static int Container(int[] arr){
        int low = 0;
        int high = arr.length-1;
        int maxArea = 0;

        while(low<high){
            int width = high - low;
            int minhight = Math.min(arr[low], arr[high]);

            int area = width * minhight;

            maxArea = Math.max(maxArea, area);

            if(arr[low]<arr[high]){
                low++;
            }else{
                high--;
            }

        }
            return  maxArea;
    
    
    }

    public static void main(String[] args) {
        int[] arr = {1,8,6,2,5,4,8,3,7};

        int result = Container(arr);
        System.out.println(result);
    }


}