public class zerosToBckOptimal {
    public static void main(String[] args) {
        
        int [] arr ={1, 0, 2, 3, 2, 2, 0, 0, 4, 5, 1};
        int n = arr.length;

        leftZeors(arr, n);
        System.out.println("after rotting array:");

        for(int i =0; i < n; i++){
            System.out.print(arr[i]+" ");
        }
    }
    static int leftZeors(int [] arr, int n){

        int j = -1;
        for(int i = 0; i < n; i++){

            if(arr[i] == 0){
                j = i;
                break;
            }
        }

        for(int i = j+1; i < n; i++){
            if(arr[i] != 0){

                swap(arr, i, j);
                j++;
            }
        }
        return j;
        }

        static int[] swap(int[]arr, int start, int end){
             
             int temp = arr[start];
             arr[start] = arr[end];
             arr[end] = temp;
        
        return arr;   
}
}

