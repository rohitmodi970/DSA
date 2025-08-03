import java.util.Scanner;

public class Matrices{
    public static void searchKey(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if (key== matrix[i][j]) {
                    System.out.println("Key "+key+" found at cell : ("+i+","+j+")");
                }
            }
        }
    }
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        int n=matrix.length;
        int m=matrix[0].length;
        Scanner sc = new Scanner(System.in);
        //input
        System.out.print("Enter matrix value: ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        //output
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        searchKey(matrix, 6);
    }
}