public class RomanTOInteger {

    public static int value(char ch){
    if (ch == 'I') {
        return 1;
    } else if (ch == 'V') {
        return 5;
    } else if (ch == 'X') {
        return 10;
    } else if (ch == 'L') {
        return 50;
    } else if (ch == 'C') {
        return 100;
    } else if (ch == 'D') {
        return 500;
    } else if (ch == 'M') {
        return 1000;
    }

    return 0;
}

    public static int returnInteger(String s){
        int sum = 0;
        for(int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            if (i + 1 < s.length() && value(ch) < value(s.charAt(i + 1))) {
                sum = sum - value(ch);
    
            }else{
                sum = sum+value(ch);
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        String s = "IV";
        System.out.println(returnInteger(s));
    }
    
}
