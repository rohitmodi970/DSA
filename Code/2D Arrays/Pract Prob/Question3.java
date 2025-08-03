public class Question3 {
    public static void Solution3(int arr[][]){
        int transMatrix[][] = new int [arr[0].length] [arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                transMatrix[j][i] = arr[i][j];
            }
        }
        for (int i = 0; i < transMatrix.length; i++) {
            for (int j = 0; j < transMatrix[0].length; j++) {
                System.out.print(transMatrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int matrix[][]={
            {1,2,3},
            {4,5,6}
        };
        Solution3(matrix);
    }
}
