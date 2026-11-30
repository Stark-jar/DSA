import java.util.HashSet;

public class LogestSubString{
    public static  void LongSUbString(String s){
        int maxcount = 0;

        int left = 0;
        HashSet<Character> set = new HashSet<>();

        for(int right = 0; right<s.length(); right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
        
        set.add(s.charAt(right));
        int length = right-left+1;
        if(length>maxcount){
            maxcount = length;
        }
        }
        System.out.println(maxcount);
        
    }

    public static void main(String[] args) {
        String s = "dvdf";
        LongSUbString(s);
    }
}