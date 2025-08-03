public class Question2 {
    public static void Solution2(int arr[][]){
        int sum=0;
        for (int j = 0; j < arr[0].length; j++) {
            sum+=arr[1][j];
        }
        System.out.println("sum of the numbers in the second row of the array : "+sum);
    }
    public static void main(String[] args) {
        int arr[][] = {{1,4,9},{11,4,3},{2,2,3}};
        Solution2(arr);
    }
}
