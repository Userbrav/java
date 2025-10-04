package strings;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        
        Scanner ob = new Scanner(System.in);
        String s1 = ob.nextLine();
        
        String rev = ""; 


        for(int i = s1.length() -1; i>=0; i--)

            rev = rev +s1.charAt(i);

        if(s1.equals(rev))

            System.out.println("the string is palindrome ");
        else
            System.out.println("the string is not palindrome");

        

    }
    
    
}
