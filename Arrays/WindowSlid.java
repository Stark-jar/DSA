public class WindowSlid {
    public static void main(String[] args) {
        int [] arr= {5,6,7,8};
        int sum = 0;
        int k = 2;
        
        for(int i=0; i<k; i++){
            sum = sum+arr[i];
        }
        System.out.println("Fisrt k sum is: "+sum);

        for(int j=k; j<arr.length; j++){
            sum = sum - arr[j-k] + arr[j];
            System.out.println(sum);
        }
        System.out.println("The after 2Slide sum is: "+sum);

    }
}
