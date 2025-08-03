public class Max_SubArray_prefixsum {
    public static void max_sub_array(int num[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int [num.length];
        prefix[0] = num[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1]+num[i];
        }
        for(int i=0;i<num.length;i++){
            System.out.println("Prefix: "+prefix[i]);
            int start = i;
            for(int j=i;j<num.length; j++){
                int end = j;
                currSum= start ==0?prefix[end] : prefix[end] -prefix[start -1];
                System.out.println("Sum Of subArray: "+currSum);
                if (currSum>maxSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max sum of SubArrays = "+maxSum);
    }
    public static void main(String[] args) {
        int number[] = {1,-2,6,-1,3};
        max_sub_array(number);
    }
}
