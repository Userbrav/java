import java.util.Arrays;

public class findSup {
    public static void main(String[] args) {
        int[] num = {2, 3, 4, 2, 7, 8, 3};
        Arrays.sort(num);
        int ptr = 0;
        for (int i = 1; i < num.length; i++) {
            if (num[i] != num[ptr]) {
                ptr++;
                num[ptr] = num[i];
            }
        }
        System.out.println(ptr + 1); // Number of unique elements
    }
}
