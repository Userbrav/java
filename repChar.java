public class repChar {
    public static void main(String[] args) {
        Repchar("geeks gor geeks", 6, 'f');
    }
    public static void Repchar(String s, int ind, char c){
        System.out.println("original str"+" :" +s);

        s = s.substring(0, ind) + c + s.substring(ind + 1);

        System.out.println("after substring"+": " +s);
    }
}
