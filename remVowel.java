package strings;

public class remVowel {

    public static void main(String[] args){

        String str = "shriman";
        String str1 = " ";

        System.out.println("before replacing :" +str);

        str1 = str.replaceAll("['a','e','i','o','u']"," " );

        System.out.println("after replcing the value :" +str1);
    }
    
}
