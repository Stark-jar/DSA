public class LongestPalindrome {
    public static String longestPalindrome(String s){
        //char[] c = s.toCharArray();
        String result = "";
        for(int i=0; i<=s.length()-1; i++){
            for(int j =i; j<=s.length()-1; j++){
                String sub = s.substring(i,j+1);
                String reverse = new StringBuilder(sub).reverse().toString();

                if(sub.equals(reverse)){
                    if(sub.length()>result.length())
                        result = sub;
                    
                }
            }


        }
          return  result;
    }
    public static void main(String[] args) {
        String s = "babad";
        String result = longestPalindrome(s);
        System.out.println(result);
    }
    
}
