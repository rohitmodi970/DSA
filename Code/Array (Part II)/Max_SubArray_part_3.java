public class Max_SubArray_part_3 {
    public static void kadanes(int num[]){//Kadanes Algorithm
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            currSum +=num[i];
            if (currSum<0) {
                currSum=0;
            }
            if (currSum>maxSum) {
                maxSum = currSum;
            }
        }
        // if given array has all negative elements then we will apply this
        if (maxSum==0) {
            maxSum = Integer.MIN_VALUE;
            for(int i=0;i<num.length;i++){
                if (maxSum<num[i]) {
                    maxSum =num[i];
                }
            }
            
        }
        System.out.println("Max sum of SubArray using kadanes Algo's: "+maxSum);
    }
    public static void main(String[] args) {
        // int number[] = {-2,-3,4,-1,-2,1,5,-3};
        // int number[] = {1,-2,6,-1,3};
        int number[] = {-1,-2,-6,-9,-3};
        kadanes(number);

    }
}
