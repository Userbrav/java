package strings;

public class uppercase {
    public static void main(String[] args) {

        StringBuilder a = new StringBuilder("KC RESTARANT");

        System.out.println(a);

        for(int i = 0; i < a.length(); i++){

            if(a.charAt(i) >= 65 && a.charAt(i) <= 90){
                
                int c = (int)a.charAt(i) + 32;
                a.setCharAt(i,(char)c);

            }
        }
        System.out.println(a);
        
    }

    
    
}
