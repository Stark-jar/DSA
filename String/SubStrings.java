public class SubStrings {
    public static void SubstringIS(String s){
        
        for(int i=0; i<=s.length()-1; i++){
            String result = "";
            for(int j=i; j<s.length(); j++){
               result=result+s.charAt(j);
               
            }
           System.out.println(result);
        }
      //  return result;
    }

    public static void main(String[] args) {
        SubstringIS("abhishek");
        
    }
}
