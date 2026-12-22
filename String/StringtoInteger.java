public class StringtoInteger {
    public static int StrInt(String s){  //-42
         int num = 0;
         int store = 0;
         int sign = 1;

        int i = 0;
        while (s.charAt(i) == ' ') {
            i++;
            
        }
        if (i < s.length() && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
          if (s.charAt(i) == '-') {
            sign = -1;
          }
        i++;
        }
        while (i<s.length()) {
            char ch = s.charAt(i);
            

            if((ch>='a' && ch<='z') || (ch>='A' && ch<= 'Z') || s.charAt(i+1) == '-' || s.charAt(i+1) == '+'){
                break;
            }

           /*  if(ch == ' '){
                i++;
            } */else{
                store = ch - '0';
            }
            if(store>=1 && store<=9){
                num = num * 10 + store * sign;
                
            }else{
                return  0;
            }
            i++;
            
            
        }
        return num;
        
    }

    public static int atioNumber(String s){
        int num = 0;
        int store = 0;
        int sign = 1;
        int i = 0;

        while (i<s.length() && s.charAt(i) == ' ') {
            i++;    
        }

        if(i<s.length() && (s.charAt(i) == '-' || s.charAt(i) == '+')){
            if(s.charAt(i) == '-'){
                sign = -1;
            }
            i++;
        }
        while (i<s.length()) {
            char ch = s.charAt(i);

            if(ch<'0' || ch >'9'){
                break;
            }
            store = ch - '0';

             if (num > Integer.MAX_VALUE / 10 ||
            (num == Integer.MAX_VALUE / 10 && store > 7)) {
            return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            num = num * 10 + store;
            i++;
            
        }
        return num*sign;
    }

    public static void main(String[] args) {
        String s = "-42";
       // System.out.println(StrInt(s));
       System.out.println(atioNumber(s));
    }
}
