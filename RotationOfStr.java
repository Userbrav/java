public class RotationOfStr {
    public static void main(String[] args) {
        String s1 = "abcd";
        String s2 = "cdbb";

        if(s1.length() == s2.length() && (s1 + s1).contains(s2)){
            System.out.println("this is rotation of each other");
        }
        else{
            System.out.println("not an rotations");
        }
    }
}
