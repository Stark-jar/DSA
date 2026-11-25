public class ReverceStings { //557 Reverce Words in Strings
    public static String ReverceString(String s){
        int start = 0;
        int end = 0;
        String result = " ";
        while (end<s.length()) {
            if(s.charAt(end) == ' ' || end == s.length()-1){
        
                int wordEnd;
                if(s.charAt(end) == ' '){
                    wordEnd = end-1;
                }else {
                    wordEnd = end;
                }
            
            for(int i = wordEnd; i>=start; i--){
                result = result+s.charAt(i);
            }
            if(end<s.length()){
                result = result+" ";
            }
            
            start = end + 1;
            
        }
        end++;
            
            
        }
        return result;

    }

    public static int CountLastWords(String s){
        int count = 0;

        for(int i = s.length()-1; i>=0; i--){
            if(s.charAt(i) == ' '){
                break;
                
            }
            count++;
        }
        return count;
    }

    public static int CountLargeWord(String[] s){
        int maxWord = 0;

        for(int i = 0; i<s.length; i++){
            int count = 1;
            for(int j = 0; j<s[i].length(); j++){
                if(s[i].charAt(j) == ' '){
                    count++;
                }
                if(count>maxWord){
                    maxWord = count;
                }

            }
        }
        return maxWord;
    }

    public static void main(String[] args) {
        String s = "Let's take LeetCode contest";
        String[] s1 = {"Let's take LeetCode contest","You are best boy in the world i think"};
        String result = ReverceString(s);
        System.out.println(result);

        int result1 = CountLastWords(s);
        System.out.println(result1);

        int result2 = CountLargeWord(s1);
        System.out.println(result2);
        
    }
    
}
