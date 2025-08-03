public class Question2 {
    public static int q2(int nums[],int target){
        if (nums.length ==1) {
            return -1;
        }
        else{
            if (target == 0) {
                return nums[0];
            }
            
            return -1;
        }
        
    }
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2};
        System.out.println(q2(nums, 3));
        // q2(nums, 0);
    }
}
