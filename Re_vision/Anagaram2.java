import java.util.Arrays;

public class Anagaram2 {
    public static void CharSort(char[] ch){
        for(int i = 0; i<ch.length; i++){
            for(int j = 0; j<ch.length-1-i; j++){
                if(ch[j]>ch[j+1]){
                    char temp = ch[j];
                    ch[j] = ch[j+1];
                    ch[j+1] = temp;
                }
            }
        }
        
    }
    public static boolean IsAnagram(String s,String t){
        if(s.length() != t.length()){
            return false;
        } else{
            char[] ch1 = s.toCharArray();
            char[] ch2 = t.toCharArray();

            CharSort(ch1);
            CharSort(ch2);

            if(Arrays.equals(ch1, ch2)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String S = "abhishto";
        String T = "Abhishto";
        System.out.println(IsAnagram(S, T));
    }
}
