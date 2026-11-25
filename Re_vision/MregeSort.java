public class MregeSort {
    
    public static void MregeS(int[] arr,int low,int high){
        if(low>=high){
            return ;
        }

        int mid  = low + (high - low) / 2;

        MregeS(arr,low,mid);
        MregeS(arr, mid+1, high);
        Mrege(arr,low,mid,high);
        
    }

    public static void Mrege(int[] arr,int low,int mid,int high){
        int i = low;
        int j = mid+1;
        int k = 0;

        int[] temp = new int[high-low+1];

        while(i<=mid && j<=high){
            if(arr[i]<=arr[j]){
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i<=mid) {
            temp[k] = arr[i];
            i++;
            k++;
            
        }
        while(j<=high){
            temp[k] = arr[j];
            j++;
            k++;
        }

        for(int x = low; x<=high; x++){
            arr[x] = temp[x-low];
        }

    }

    public static void main(String[] args) {
        int[] arr = {4,17,23,5,2,1};
        MregeS(arr,0,arr.length-1);

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
