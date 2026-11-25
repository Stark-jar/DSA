public class Stringpalindrome {
    public static void main(String[] args) {
        String name="Abhi";
        String revrse="";
        for(int i=name.length()-1; i>=0; i--){
            revrse=revrse+name.charAt(i);
        }
        System.out.println(revrse);
        if(revrse.equals(name)){
            System.out.println("The name is Palindrom");
        }else {
            System.out.println("not Palindrome");
        }
    }
    
}
