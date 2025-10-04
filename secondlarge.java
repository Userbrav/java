 package Arrays;

import java.util.Scanner;

public class secondlarge {
    public static void main(String[] args) {
        
    
    int [] arr = {12,12,10,10,10};
    System.out.println(secondLarge(arr));
    
}
static int secondLarge(int [] arr){
    int max1 = 0;
    int max2 = 0;
   
    if(arr[0] > arr[1]){
       
        max1 = arr[0];
        max2 = arr[1];
    }else if(arr[1] < arr[2]){
        
        max2 = arr[0];
        max1 = arr[1];
    }
    for(int i =2 ; i<arr.length; i++){
        
        if(arr[i] > max1){
           
            max2 = max1;
            max1 = arr[i];

        }else if(arr[i] > max2){
           
            max2 = arr[i];   
        }
    }
    return max2;
}
}
