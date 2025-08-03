public class isPower_of_Two {
    private static boolean solutions(int n){
        return (n & (n - 1)) == 0 ;
    }
    public static void main(String[] args) {
        System.out.println("Is 8 a power of two? " + solutions(8)); 
        System.out.println("Is 10 a power of two? " + solutions(10)); 
        System.out.println("Is 16 a power of two? " + solutions(16)); 
        System.out.println("Is 0 a power of two? " + solutions(0)); 
        System.out.println("Is -2 a power of two? " + solutions(-2)); 
    }
}
