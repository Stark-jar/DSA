class Permuation1920 {
    public static void Permuations(int[] arr){
        int[] ans = new int[arr.length];
        for(int i = 0; i<arr.length; i++){
            ans[i] = arr[arr[i]];
        }
        for(int i = 0; i<ans.length; i++){
        System.out.print(ans[i]+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,2,1,5,3,4};
        Permuations(arr);
    }
}