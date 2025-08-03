public class TwoSum{
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            // for(int j=i+1;j<nums.length;j++){
                // if(nums[i]+nums[j] == target){
                if(nums[i]+nums[i+1] == target){
                    // return new int[]{i, j};
                    return new int[]{i, i+1};
                }
            // }
        }
        return null;
    }
}