public class CommanPrefix {
    public static void main(String[] args) {

        String [] words = {"flower","flow","flight"};
        String ShortWord = words[0];
        int shortestWord = words[0].length();

       for(int i=1; i<words.length; i++){  //here its go to words.length ok 
            if(words[i].length()<shortestWord) {  //if words[i] lenth is lessthen next word so next word become shortword
                ShortWord = words[i];
                shortestWord=words[i].length();
            }
        } 
        String prefix="";
        for(int i=0; i<shortestWord; i++){
            int count = 0;
            for(int j=0; j<words.length; j++){
                if(ShortWord.charAt(i)==words[j].charAt(i)){  //its means Shortword first charecter in words--> first word first letter is same? 
                   count++;
                }
            }
            if(words.length==count){
                prefix=prefix+ShortWord.charAt(i);
                
            }
            if(words.length!=count){
                break;
            }
        }
         System.out.println(prefix);
   
    }
}
