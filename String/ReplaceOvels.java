import java.util.*;
public class ReplaceOvels {

    static boolean isOvels(char ch) {
     return ch=='A' || ch=='E' || ch =='I' || ch =='O' ||  ch =='U'
                || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch== 'u';
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The String:");
        String name = sc.nextLine();
        
        char[] arr = name.toCharArray();
         int i = 0;
         int j = arr.length-1;
         while(i<j){

            if(!isOvels(arr[i])){
                i++;
            }
            if(!isOvels(arr[j])){
                j--;
            }
                    if(isOvels(arr[i]) && isOvels(arr[j])) {
                        char temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                        i++;
                        j--;
                    }
                    
                }
                
            
        
        System.out.println(arr);
            }
    }
    
        
    

