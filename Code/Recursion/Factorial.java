public class Factorial {
    public static int sol(int n){
        if(n==0){
            return 1;
        }
        int fnm1 = sol(n-1);
        int fn = n*fnm1;
        return fn;
    }
    public static void main(String[] args) {
        System.out.println("The factorial of 6 :"+sol(6));
    }
}
