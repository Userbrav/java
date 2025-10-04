import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class arra {
    public static void main(String[] args) {
        LinkedList<Integer> arrlist = new LinkedList<>();
        int[] arr = {12,24,35,78,90};
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter the size :");
           int n = arr.length;

        for(int i = 0 ; i < n; i++){
            arrlist.add(i,arr[i]);
        }

        for(int i = 0; i < n; i++){
            System.out.print(arrlist.get(i)+" ");
        }

        // System.out.println(arrlist.remove(1));
        // System.out.println(arrlist.contains(30));
        // System.out.println(arrlist.set(2, 33));
        // System.out.print(arrlist);
    }
}
