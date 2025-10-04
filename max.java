package Arrays;

public class max {
    public static void main(String[] args) {
        int arr[] ={22,5,4,88};
        int max = arr[0];
        
        for(int i = 0; i<= arr.length; i++){
            if( arr[i] > max){
                max = arr[i];
            }

            System.out.println(max);
          
        }
          

    }
    
}
