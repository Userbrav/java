import java.util.Scanner;

public class leftRight{
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};

        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();
        int[] res = rotateLeft(arr,d);
        for(int num : res){
        System.out.println(num);
        }
        
    }
    static int[] rotateLeft(int [] arr,int d){
        int n = arr.length;
       
        for(int j =0; j < d; j++)
        {
        int  temp = arr[0];

        for(int i =1; i < n; i++){
             
            arr[i-1] = arr[i]; 

        }
          arr[n-1] = temp;
       
          
    }
    return arr;
}
    
}

