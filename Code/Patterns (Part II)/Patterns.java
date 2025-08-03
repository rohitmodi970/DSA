public class Patterns{

    //Hollow Rectangle
    public static void hollow_rectangle(int totrows,int totcols){
        //outer loop
        for(int i=1;i<=totcols;i++){
            //inner loop
            for(int j=1;j<=totrows;j++){
                if (i==1 || j==1 || i==totcols || j==totrows) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
//inverted & Rotated Half-Pyramid
    public static void inverted_rotated_half_pyramid(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            //inner loop
            for(int j=1;j<=n-i;j++){
                System.out.print("   ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public static void inverted_half_pyramid_with_num(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            //inner loop
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            // for(int j=1;j<=n-i;j++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
    }

    public static void floyds_triangle(int n){
        int counter =1;
        //outer loop
        for(int i=1;i<=n;i++){
            // inner loop
            for(int j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void O_I_triangle(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            //inner loop
            for(int j=1;j<=i;j++){
                if ((i+j)%2==0) {
                    System.out.print("1");
                }
                else{
                    System.out.print("0");

                }
            }
            System.out.println();
        }
    }
    public static void butterfly_pattern(int n){
        //1st half
        //outer loop
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            for(int j=1;j<=(2*(n-i));j++){
                System.out.print("   ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        //2nd half
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            for(int j=1;j<=(2*(n-i));j++){
                System.out.print("   ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }


    public static void solid_rhombus(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            
            for(int j=n-i;j>=1;j--){
                System.out.print("   ");

            }
            for(int j=1;j<=n;j++){
                System.out.print(" * ");

            }
            System.out.println();
        }
    }
    public static void hollow_rhombus(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            
            for(int j=n-i;j>=1;j--){
                System.out.print("   ");

            }
            for(int j=1;j<=n;j++){
                if (i==1||j==1||i==n||j==n) {
                    
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }

            }
            System.out.println();
        }
    }


    public static void diamond_pattern(int n){
        //outer loop
        //1st half
        for(int i=1;i<=n;i++){
            //inner loop
            //space
            for(int j=(n-i);j>=1;j--){
                System.out.print("   ");
            }
            //start
            for(int j=1;j<=(2*i-1);j++){
                System.out.print(" * ");
            }
           
            
            System.out.println();
        }
        //2nd half
        for(int i=n;i>=1;i--){
            //inner loop
            //space
            for(int j=(n-i);j>=1;j--){
                System.out.print("   ");
            }
            //start
            for(int j=1;j<=(2*i-1);j++){
                System.out.print(" * ");
            }
           
            
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // hollow_rectangle(15, 8);
        // inverted_rotated_half_pyramid(40);
        // inverted_half_pyramid_with_num(6);
        // floyds_triangle(5);
        // O_I_triangle(5);
        // butterfly_pattern(4);
        // solid_rhombus(5);
        // hollow_rhombus(5);
        diamond_pattern(5);
    }
}