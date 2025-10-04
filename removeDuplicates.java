import java.util.Arrays;


public class removeDuplicates{
    public static void main(String[] args) {
     {
        int [] a = {1,1,4,4,5,6,6};
        int unique = removeDup(a);
        System.out.println(unique);

        for (int i = 0; i < unique; i++) {
          System.out.print(a[i]+" ");   
        }
        
}
    }
 static int removeDup(int [] a){
   int ptr = 0;
   for(int i = 0; i< a.length; i++){
    
    if(a[i] != a[ptr])
    {
       ptr++;
      a[ptr] =a[i];
       
       
    }

   }
   return ptr+1 ;
}

    }

    