package Arrays;

import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        
        int [] arr = {2,4,5,1,7,9};
    
        System.out.println(sumOfArray(arr));
    }

    static int sumOfArray(int [] arr){

        int sum = 0;

        for(int i = 0; i < arr.length; i++){

            sum += arr[i];
        }

        return sum;
    }
    
}
