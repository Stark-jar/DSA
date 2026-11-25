public class MajorityElement {
    public static int MajorityEl(int[] arr){

        int major = arr.length / 2;
        int number = 0;
        for(int i = 0; i<arr.length; i++){
            int count = 0;
            for(int j = 0; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    count++;
                }

            }
            if(count>major){
                number = arr[i];

            }
        }
        return number;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
        int result = MajorityEl(arr);
        System.out.println(result);
    }
}
