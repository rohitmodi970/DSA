public class Question1{
    public static void Solution1(int arr[][]){
        int count =0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == 7) {
                    count++;
                }
            }
        }
        System.out.println("Number of 7's in 2d array: "+count);
    }
    public static void main(String[] args) {
        int arr[][] = {{4,7,8},{8,8,7}};
        Solution1(arr);
    }
}