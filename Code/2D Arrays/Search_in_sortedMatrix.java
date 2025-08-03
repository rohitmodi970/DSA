public class Search_in_sortedMatrix {
    public static boolean staircaseSearch(int matrix[][], int key) {



        int col= matrix[0].length - 1;
        int row= 0;
        while (col>= 0 && row<matrix.length) {
            //move left
            if (matrix[row][col] > key ) {
                col--;
            }
            //move down
            else if (key > matrix[row][col] ) {
                row++;
            } else if (key == matrix[row][col]) {

                System.out.println("Key found at index : (" + row+ "," + col+ ")");
                return true;
            }
        }  
        
           
            System.out.println("Key not found");
        return false;
        // int m = matrix[0].length - 1;
        // int n = matrix.length - 1;
        // int i = 0;
        // while (m >= 0) {
        //     //move left
        //     if (matrix[i][m] > key ) {
        //         m--;
        //     }
        //     //move down
        //     else if (key > matrix[i ][m] ) {
        //         i++;
        //     } else if (key == matrix[i][m]) {

        //         System.out.println("Key found at index : (" + i + "," + m + ")");
        //         break;
        //     } else {
        //         //
        //         System.out.println("Key not found");
        //         i = 0;
        //     }
        // }
        // while (n >= 0) {
        //     //move up
        //     if (matrix[i ][m] > key ) {
        //         n--;
        //     }
        //     //move right 
        //     else if (key > matrix[i ][m] ) {
        //         i++;
        //     } else if (key == matrix[i ][m]) {

        //         System.out.println("Key found at index : (" + i + "," + m + ")");
        //         break;
        //     } else {
        //         //
        //         System.out.println("Key not found");
        //     }
        // }
    }
    public static void main(String[] args) {
        int matrix[][]={
            {10,20,30,40},
            {15,25,35,45},
            {27,29,37,48},
            {32,33,39,50},
        };
        staircaseSearch(matrix, 39);
    }
}
