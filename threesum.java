import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
public class threesum {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7,10};
        System.out.println(thresum(nums, 10));
    }
    public static List<List<Integer>> thresum(int[] nums, int target){
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for(int i =0; i <n; i++){
            for(int j = i+1; j < n; j++){
                for(int k = j+1; k < n; k++){
                    if(nums[i] + nums[j] + nums[k] == target){
                        List<Integer> triplets =  Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(triplets);

                        if(!result.contains(triplets)){
                            result.add(triplets);
                        }
                    
                    }
                }
            }
        }
        return result;
    }
}
