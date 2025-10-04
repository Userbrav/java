import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.*;

public class hashhsett {
    public static void main(String[] args) {
       TreeSet<Integer> hs = new TreeSet<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
   
        for(int i = 0; i < n; i++){
            hs.add(sc.nextInt());
        }
        ArrayList<Integer> arrli = new ArrayList<>(hs);
        for(int i = 0; i < arrli.size(); i++){
            System.out.println(arrli.get(i) +" ");
        }
    }
}
