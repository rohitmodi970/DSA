import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

public class Question5 {
    public static void q5(int nums[]) {
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (i != j || i != k || j != k) {
                        if ((nums[i] + nums[j] + nums[k]) == 0) {

                            List<Integer> triplet = new ArrayList < Integer > ();
                            triplet.add(nums[i]);
                             triplet.add(nums[j]); 
                             triplet.add(nums[k]); 
                             Collections.sort(triplet); 
                             result.add(triplet); 
                        }
                    }
                }
            }
        }
        result = new ArrayList<List<Integer>> (new LinkedHashSet<List<Integer>> (result));
        System.out.println("Result: "+result);
    }

    public static void main(String[] args) {
        // int nums[]={-1,0,1,2,-1,-4};
        int nums[] = { -2, -2, 0, 2 };
        q5(nums);
    }
}
