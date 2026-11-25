public class Chats1 {
    public static void RverceString(){
        String name = "Stark";
        String result = "";

        for(int i = name.length()-1; i>=0; i--){
            result = result+name.charAt(i);
        }

        System.out.println(result);
    }

    public static void CountOvels(){
        String name = "Abhishek";
        int count = 0;
        for(int i = 0; i<name.length(); i++){
           if(name.charAt(i) == ' '){
            continue;
           }
           if(name.charAt(i)=='A' || name.charAt(i) == 'E' || name.charAt(i) == 'I' || name.charAt(i) == 'O' || name.charAt(i) == 'U' ||
              name.charAt(i) == 'a' || name.charAt(i) == 'e' || name.charAt(i) == 'i' || name.charAt(i) == 'o' || name.charAt(i) == 'u' ){
                count++;
              }
        }
        System.out.println("The Vowels in Given String: "+count);
    }

    public static void NonRepatingword(){
        String  name = "swiss";


        for(int i = 0; i<name.length(); i++){
            int count = 0;
            for(int j = 0; j<name.length(); j++){
                if(name.charAt(i) == name.charAt(j)){
                    count++;
                }
            }
                if(count == 1){
                    System.out.println(name.charAt(i));
                    break;
                }

            
        }
    }

    public static void RemoveDuplicate(){
        String name = "programming";
        String result = "";

        

        for(int i = 0; i<name.length(); i++ ){
            boolean isDuplicate = false;  
            for(int j = 0; j<i; j++){
                if(name.charAt(i) == name.charAt(j)){
                    isDuplicate = true;
                }
            }
            if(!isDuplicate){
                result = result+name.charAt(i);
            }
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        RverceString();
        CountOvels();
        NonRepatingword();
        RemoveDuplicate();

    }
}
