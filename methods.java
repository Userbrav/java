public class methods {
    public static void main(String[] args) {
            String s1 = "hello";
            String s2 ="hello";
            System.out.println(s1==s2);
            System.out.println(s1.equals(s2));

            System.out.println(s1.length());

            System.out.println(s1.indexOf('l'));

            System.out.println(s1.lastIndexOf('l'));

            System.out.println(s2.charAt(4));

            // s1 = s1 + "world";
            // System.out.println("conatenation " +s1);

            System.out.println(s1.compareTo(s2));

            String s3 = "  shriman  ";
            s3 = s3.trim();
            System.out.println(s3);

            String s4 = "java-is -easy-language";
            String[] strs = s4.split("-");
            for(String res : strs){
                System.out.println(res);
            }

            String s5 ="hello";
            String s6 = "HELLO";
            System.out.println(s5.equalsIgnoreCase(s6));

            String str ="shriman";
            System.out.println(str.substring(2));

            System.out.println(str.substring(2, 4));

            System.out.println(str.subSequence(2, 4));

            System.out.println(str.subSequence(1, 3));
            
    }
}
