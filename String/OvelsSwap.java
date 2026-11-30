public class OvelsSwap {
    public static boolean isOvel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static void SwapOvel(String s){
        s = s.toLowerCase();

       char[] ch = s.toCharArray();
       int  left = 0;
       int  right = ch.length-1;

       while(left<right){
        if(!isOvel(ch[left])){
            left++;
        }
        if(!isOvel(ch[right])){
            right--;
        } 
        if(isOvel(ch[left]) && isOvel(ch[right])) {
            
        
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
            
        }
        
        
      }

      System.out.println(ch);
      }

    

    public static void main(String[] args) {
        String s = "Abhishek";
        SwapOvel(s);
    }
}
