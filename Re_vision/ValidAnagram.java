import java.util.Arrays;

public class ValidAnagram {
    public static boolean IsAnagram(String s,String t){
        if(s.length() != t.length()){
            return false;
        } else{
            char[] ch1 = s.toCharArray();
            char[] ch2 = t.toCharArray();

            Arrays.sort(ch1);
            Arrays.sort(ch2);

            if(Arrays.equals(ch1, ch2)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "Abhishek";
        String t = "Abhishek";
        System.out.println(IsAnagram(s, t));
    }
}
