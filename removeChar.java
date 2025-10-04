package strings;

public class removeChar {
    public static void main(String[] args) {
        
        String s ="s+h#3$ri^m!an";

        String s1 = s.replaceAll("[^a-zA-Z]","" );

        System.out.println(s1);
  }
}
