import java.util.ArrayList;
import java.util.Arrays;

public class Chats3Anagram {

    public static boolean isAnagram(){
        String str1 = "anagram";
        String str2 = "nagaram";
        boolean isAna = false;

        if(str1.length() != str2.length()){
            return isAna;
        } else{
            char[] ch1 = str1.toCharArray();
            char[] ch2 = str2.toCharArray();

            Arrays.sort(ch1);
            Arrays.sort(ch2);

            if(Arrays.equals(ch1, ch2)){
                isAna = true;
            }
        }
        return isAna;
    }

    public static void GroupAnagram(){
        String[] s = {"eat", "tea", "tan", "ate", "nat", "bat"};
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        boolean[] visited = new boolean[s.length];

        for(int i = 0; i<s.length; i++){
            if(visited[i]){
                continue;
            }
            ArrayList<String> group = new ArrayList<>();

            char[] c1 = s[i].toCharArray();
            Arrays.sort(c1);

            group.add(s[i]);
            visited[i] = true;

            for(int j = i+1; j<s.length; j++){
                if(visited[j]){
                    continue;
                }
                char[] c2 = s[j].toCharArray();
                Arrays.sort(c2);

                if(Arrays.equals(c1, c2)){
                    group.add(s[j]);
                    visited[j] = true;
                }
            }
        result.add(group);
            
        }
        System.out.println(result);
    
    }

    public static void main(String[] args) {
        boolean resul = isAnagram();
        System.out.println(resul);
        GroupAnagram();
    }
    
}
