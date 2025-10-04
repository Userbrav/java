package Arrays;

public class maxmin {
    public static void main(String[] args) {
        int [] arr = {15,12,1,90,80};

        int max = arr[0];
        int min = arr[0];

        for(int i =1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);

        for(int i =1; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(min);

              
    }
    
    
}
