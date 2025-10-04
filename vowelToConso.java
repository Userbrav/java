public class vowelToConso {
    public static void main(String[] args) {
        String s1 = "hello world";
        
        int vowel = 0;
        int consonant = 0;

        s1 = s1.toLowerCase();
        
        for(int i =0; i <s1.length(); i++){
            char a1 = s1.charAt(i);

            if(a1 >= 'a' && a1 <= 'z'){
            if(a1 == 'a' || a1 == 'e' || a1 =='i' || a1 =='o' || a1 =='u'){
                vowel++;
            }
            else{
                consonant++;
            }
        }
    }
    System.out.println(vowel);
    System.out.println(consonant);
    
}
}
