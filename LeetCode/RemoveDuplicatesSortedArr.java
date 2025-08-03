public class RemoveDuplicatesSortedArr {
    public int removeDuplicates(int[] nums) {
        int j=0;
        if(nums.length>0){
                int newnums[] = new int[nums.length];
                newnums[0]=nums[0];
                j++;
                for(int i=1;i<nums.length;i++){
            
                 if(newnums[j-1] != nums[i]){

                    newnums[j] = nums[i];
                     j++;
                    }
                }
                for (int i = 0; i < newnums.length; i++) {
                     nums[i] = newnums[i];
                    }
             }
        
        return j;
    }
    public static void main(String[] args) {
        RemoveDuplicatesSortedArr rdsa = new RemoveDuplicatesSortedArr();
        int[] nums = {1};
        System.out.println(rdsa.removeDuplicates(nums));
        for (int i = 0; i < rdsa.removeDuplicates(nums); i++) {
            
            System.out.print(nums[i] + " ");
        }
    }
}
