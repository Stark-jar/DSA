import java.util.HashMap;
import java.util.HashSet;

public class LongestSubStringK {  //Longest sub string with At least K Repeating Charecters

    public static int LongestSubString(String s,int k){ //aaabb
        int sum = 0;
        HashSet<Character> set = new HashSet<>();
        for(int i = 0; i<s.length(); i++){
            int count = 0;
            for(int j = 0; j<s.length(); j++){
                if(!set.contains(s.charAt(i)) && s.charAt(i) == s.charAt(j)){
                    count++;

                }
               
            }
            if(count>=k){
                sum += count;
            }
             set.add(s.charAt(i));

        }

        return sum;

    }

    //Second Approach optimise code

    public static int LongestSub(String s,int k){
        int maxLength = 0;

        for(int i = 0; i<s.length(); i++){
            HashMap<Character,Integer> map = new HashMap<>();
            for(int j = i; j<s.length(); j++){
                char ch = s.charAt(i);
                map.put(ch,map.getOrDefault(ch, 0)+1);
                boolean isvalid = true;
                for(int value : map.values()){
                    if(value < k){
                        isvalid = false;
                        break;
                    }
                }
                if(isvalid){
                    maxLength = Math.max(maxLength, j-i+1);
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "aaabb";
        //String s = "ababbc";
       // System.out.println(LongestSubString(s, 3));
       System.out.println(LongestSubString(s, 3));
    }
    
}
