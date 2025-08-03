public class SubArray {
    public static void subarray(int num[]){
        for(int i=0;i<num.length;i++){
            int start = i;
            for(int j=i;j<num.length;j++){
                int end =j;
                int sum =0;
                for(int k=start;k<=end;k++){//print
                    System.out.print(num[k]+" ");//subarray
                    sum+=num[k];
                }
                // System.out.print(" | ");
                System.out.println(" | ,Sum Of subarray: "+sum);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10,12};
        subarray(numbers);
    }
}
