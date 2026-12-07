//package Re_vision;

public class RemovePrefix {
    public static void main(String[] args) {
        String name = "aabbabcd";
        String result = "";
        char[] arr = name.toCharArray();
        for(int i = 0; i<arr.length-1; i++){
            
            if(arr[i]!=arr[i+1]){
                result=result+arr[i];
                

            }if(arr[i]==arr[i+1]){
                result = result+arr[i];
                i++;
            }
        }
        System.out.println(result);
    }
    
}
