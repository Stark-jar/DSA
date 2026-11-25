import java.util.Arrays;

public class AnagramString {

    public static void CheckitAnagram(){
        String str1 = "listen";
        String str2 = "silent";

        if(str1.length() != str2.length()){
            System.out.println("Not Anagram");
        } else{

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        if(Arrays.equals(ch1, ch2)){
            System.out.println("Its Anagram");
        }else {
            System.out.println("not anagram");
        }
    }
}

    public static void main(String[] args) {
        CheckitAnagram();
    }
    
}
