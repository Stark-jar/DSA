//package Re_vision;

public class CommanPrefix {
    public static void main(String[] args) {
        String[] words = {"flower","flow","fligh"};
        int shortestword = words[0].length();
        String shortword = words[0];

        for(int i = 0; i<words.length; i++){
            if(words[i].length()<shortestword){
                shortestword = words[i].length();
                shortword = words[i];
            }
        }
        System.out.println(shortword);
        System.out.println(shortestword);

    
        String prefix = "";
        for(int i = 0; i<shortword.length(); i++){
            int count = 0;
            for(int j = 0; j<words.length; j++){
                if(shortword.charAt(i)==words[j].charAt(i)){
                    count++;
                }
            }

        
        if(count == words.length){
            prefix = prefix+shortword.charAt(i);
        }
        if(count != words.length){
            break;
        }
    }
    System.out.println(prefix);
}
}
