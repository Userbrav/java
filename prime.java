public class prime {
    public static void main(String[] args) {
        int n = 36;
        int count = 0;
        for(int i =1; i <=Math.sqrt(n); i++){
            if(n % i ==0){
                count = count +1;

                if(n /i != i)
                count = count+1;

            }
            if(count > 2){
                break;
            }
        }
        if(count == 2){
            System.out.println("it is an prime no" +n);
        }
        else{
            System.out.println("not an prime");
        }
    }
}
