public class Pattern{
    public static void main(String[] args) {
        //v1
        for (int i = 0; i < 4; i++) {
            for(int j =0;j<=i;j++){

                System.out.print("* ");
            }
            System.out.println();
        }
        //v2
        // int n =4;
        // for (int i = 0; i < n; i++) {
        //     for(int j =1;j<=(n-i);j++){

        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        //v3
        // int n=4;
        // for (int i = 1; i <= n; i++) {
        //     for(int j =1;j<=i;j++){

        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        //v4
        int n=4;
        char c = 'A';
        for (int i = 1; i <= n; i++) {
            for(int j =1;j<=i;j++){

                System.out.print(c);
                c++;
            }
            System.out.println();
        }
    }
}