package strings;

public class remWhiteSpaces {
    public static void main(String[] args) {
        
        String s = "kc restaurant";

       StringBuilder sb = new StringBuilder();

       String[] s1 = s.split("[\\s]");

       for(String str : s1){
         sb.append(str);
       }
       System.out.println(sb);

    }
    
}
