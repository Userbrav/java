package Arrays.collections;

import java.util.ArrayList;
import java.util.List;

public class arraylist {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<Integer>();
        nums.add(2);
        nums.add(5);
        nums.add(10);
        nums.add(2);

        System.out.println(nums.get(1));

        System.out.println(nums.size());

        System.out.println(nums.isEmpty());

        System.out.println(nums.remove(2));

        System.out.println(nums.add(15));

        System.out.println(nums.equals(2));

        for(int n : nums){
            System.out.println(n);
        }
    }
}
