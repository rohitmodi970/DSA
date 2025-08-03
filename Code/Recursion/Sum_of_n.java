public class Sum_of_n {
    public static int sol(int n){
        if(n==1) {
            return 1;
        }
        int sum_n1 = sol(n-1);
        int sn = sum_n1 +n;
        return sn;
    }
    public static void main(String[] args) {
        System.out.println("Sum of n natural number: "+sol(5));
    }
}
