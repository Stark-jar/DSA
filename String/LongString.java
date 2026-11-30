public class LongString {
    public static void Substring(String s){
        int maxcount = 0;
        int left = 0;

        while (left<s.length()) {
            boolean duplicate = false;
            int right = left;
            while (right<s.length()) {
                if(s.charAt(left) == s.charAt(right)){
                    duplicate = true;
                
            }
            if(duplicate){
                right++;
            }
        }
                int length = right+left-1;
                if(length>maxcount){
                    maxcount =length;
                }

                
             
            
        }
        System.out.println(maxcount);
    }
    public static void main(String[] args) {
        String s = "dvdf";
        Substring(s);
    }
}
