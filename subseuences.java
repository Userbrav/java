import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class subseuences {
    public static void main(String[] args) {
       String str = "abcabcbb";
       System.out.println(maxsubsequence(str));
    }
    public static Set<Character> maxsubsequence(String s){
        int left = 0,right = 0, maxlen =0;
        HashSet<Character> seen = new HashSet<>();
        Set<Character> result = new LinkedHashSet<>();

        while(right < s.length()){
            char curchar = s.charAt(right);
            if(!seen.contains(curchar)){
                seen.add(curchar);
                // maxlen = Math.max(maxlen,right-left+1);
                

                if(seen.size() > maxlen){
                    maxlen = seen.size();
                    result = new LinkedHashSet<>(seen);
                }
                right++;
            }else{
                seen.remove(s.charAt(left));
                left++;
            }
        }
        return result ;
    }

}
