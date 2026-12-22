import java.util.*;
public class RepeatedDNASequence {
    
    public static List<String> findReapte(String s){

        List<String> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();

        int j = 0;

        while(j<s.length()-10){
            int i = j;
            String sequence = "";
            int count = 0;
            while (i<s.length()) {
                if(count == 10){
                    break;
                } else {
                sequence = sequence + s.charAt(i);
                count++;
                }
            
                i++;
                
            }
            if(!set.contains(sequence)){
                set.add(sequence);
            }else if(!list.contains(sequence)){
                list.add(sequence);
                
            }
            j++;
            
            

        }
        return list;

    }

    //Second Approach using SubString method

    public static List<String> findReapteSub(String s){
        List<String> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();

        int j = 0;

        while(j<=s.length()-10){
            String sequence = s.substring(j,j+10);

            if(!set.contains(sequence)){
                set.add(sequence);
            }else if(!list.contains(sequence)){
                list.add(sequence);
            }
            j++;
        }
        return list;
    }

    public static void main(String[] args) {
        String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
        List<String> result = findReapte(s);
        System.out.println(result);

        List<String> result2 = findReapteSub(s);
        System.out.println(result2);
    }
}
