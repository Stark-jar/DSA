public class ReverceGroup {
    public void reverseInGroups(int[] arr, int k) {
                int newarray = arr.length;
                int [] ARR = new int[newarray];

                for(int start = 0; start<arr.length; start=start+k){
                    int end = Math.min(start+k-1,arr.length-1);

                int j = start;
                for(int i = end; i>=start; i-- ){
                    ARR[j]=arr[i];
                    j++;

                }

                }
                for(int m=0; m<ARR.length; m++){
                    System.out.println(ARR[m]);
                }

        
    }
    public static void main(String[] args){
        ReverceGroup s =new ReverceGroup();
        int [] arr={1,2,3,4,5};
        int k=3;
        s.reverseInGroups(arr,k);
    }
}
