public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        int n = 150;
        String binary = Integer.toBinaryString(n);
        System.out.println(binary);
        int maxcount = 0;
        int count =0;

        for(int i = 0; i < binary.length();i++){
            if(binary.charAt(i) == '1')
            {
                count++;
            }
            else{
                count = 0;
            }
            if(count > maxcount){
                maxcount = count;
            }

        }
        System.out.println(maxcount);
    }
}
