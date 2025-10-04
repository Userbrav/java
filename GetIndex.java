public class GetIndex {
    public static void main(String[] args) {
        String s  = "geeks";
        int index = 2;
       char ch = getIndex(s, index);
       System.out.println(ch);
    }
    public static char getIndex(String s, int index){
        
        return s.toCharArray()[index];
    }

}
