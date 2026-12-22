public class StringNumbers {

    public static int SumNumbers(String s){
        int sum = 0;

        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            int result = ch - '0';
            if(result>=1 && result<=9){
                sum += result;
            }

        }
        return sum;
    }

    public static void Help(){
        char ch = '2';
        int r = ch - '0';
        System.out.println(r);
    }

    public static void main(String[] args) {
        String s = "Abh55b";
        System.out.println(SumNumbers(s));

        Help();
    }
    
}
