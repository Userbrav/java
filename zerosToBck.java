public class zerosToBck {
    public static void main(String[] args) {
        int [] arr = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};
        int n = arr.length;
       
        zerosBack(arr, n);
        System.out.println("after rotating zeros to back:" );
        for(int res : arr){
            System.out.print(+res+" ");
        }

        
    }
    static int zerosBack(int[] num, int n){

        int[] temp = new int[n];
        int nz = 0;
        
        for(int i = 0; i < n; i++){
            if(num[i] != 0){
                temp[nz] = num[i];
                nz++;
            }
        }
        for(int i = 0; i < nz;i++){
            num[i] = temp[i];
        }

        for(int i = nz; i < n; i++){
            num[i] = 0;
        }
        return nz;
       
    }
    
    
}
