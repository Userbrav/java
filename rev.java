public class rev{
    public static void main(String[] args) {
        String s = "geeks";
           System.out.println( Reverse(s) );
    }
    public static String Reverse(String s){
        String rev = "";
        for(int i = s.length() -1 ; i >= 0; i--){
            rev += s.charAt(i);
        }
        return rev;
    }
}