public class StringPalindromeII {
    public static boolean IsPalindrome(String s){
        s = s.toLowerCase();
        int left = 0;
        int right = s.length()-1;
        boolean ispal = false;

        while(left<right){
            while(left<right &&Character.isLetterOrDigit(left)){
                left++;
            }
            while(left<right &&Character.isLetterOrDigit(right)){
                right--;
            }
            if(s.charAt(left) == s.charAt(right)){
                ispal = true;

            }
            left++;
            right--;
        }
        return  ispal;
    }

    public static boolean IsPalindromeCheck(String s){    //aba  {a b c a}  abc
        int left = 0;
        int right = s.length()-1;
        boolean ispal = false;


        while (left < right) {
            if(s.charAt(left) == s.charAt(right)){
                ispal = true;
            }
            if(s.charAt(left) != s.charAt(right)){
                left++;

            } else {
                right--;
            }
             left++;
             right--;
                
            }
          return ispal;
            
        }

        public static void main(String[] args) {
            String s = "abca";
            System.out.println(IsPalindrome(s));
        }
    }

