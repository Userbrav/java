import java.util.Arrays;
import java.util.Scanner;

public class leftWithKno {
    public static void main(String[] args) {
        
        int [] num ={1,2,3,4,5};
        int size = num.length;        
        int d = -1;
        d = d + size;
        leftrotate(num, size, d);
        System.out.println("array after rotation:");
       
        for (int i = 0; i < size; i++) {
            System.out.println(num[i]+ " ");
        }
       } 
    
    // static int[] leftMove(int [] num, int n , int d){

    //      d = d % n;
    //      int temp[] = new int[d];   
        
    //     for(int i =0; i < d; i++){
    //         temp[i] = num[i];
    //     }

    //     for(int i = d; i < n; i++ ){
    //         num[i-d] = num[i];
    //     }

    //     for(int i = n - d; i < n; i++){
    //         num[i] = temp[i - (n - d)];
    //     }

    //     return num;
    // }
    static void reverse(int[] num, int start, int end){

       
        while(start < end){
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;
            start++;
            end--;
        }
        
    }
    static int[] leftrotate(int [] num, int n, int d){
        reverse(num, 0, d-1);
        reverse(num, d, n-1);
        reverse(num, 0, n -1);
        return num;
    }
    
}
