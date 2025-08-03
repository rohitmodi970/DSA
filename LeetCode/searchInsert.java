public class searchInsert {
    public static int findInsertPosition(int[] nums, int target) {

        if(nums.length == 1){
            if(nums[0] == target){
                return 0;
            }
            if(nums[0]>target){
                return 0;
            }
            else{
                return 1;
            }
        }
        else{

       
        int start = 0,end = nums.length-1;
        int expectedPos = -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(nums[mid] == target ){
                if(nums[mid]==target){
                    return mid;
                }
            }
            if(nums[mid]>target){
                end = mid -1;
            }
            else{
                start = mid+1;
            }
            expectedPos =mid;
        }
        
        if(nums[expectedPos]>target){
             return expectedPos-1;
         }
        if(nums[expectedPos]<target){
             return expectedPos+1;
         }
        
        return expectedPos+1;
 }
}
}