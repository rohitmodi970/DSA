public class Max_Sub_Array{
    public static void max_sub_array(int num[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            int start = i;
            for(int j=i;j<num.length; j++){
                int end = j;
                currSum=0;
                for(int k=start;k<=end;k++){
                    currSum+=num[k];
                }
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