import java.util.*;
public class ValidParantesis {
    public static boolean isValidP(String s){
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' ||ch == '['){
                stack.push(ch);
            } else if(ch == ')' || ch == '}' || ch == ']'){

                if(stack.isEmpty()){
                    return false;
                } else{
                    char popped = stack.pop();
                    if((popped == '(' && ch == ')' )||
                       (popped == '{' && ch == '}') ||
                       (popped == '[' && ch == ']')){
                        continue;
                    } else{
                        return  false;
                    }
                }
            }

        }
        return stack.isEmpty();

    }

    public static void main(String[] args) {
        String s = "()[";
        System.out.println(isValidP(s));
    }
}
