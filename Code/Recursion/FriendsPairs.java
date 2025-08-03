public class FriendsPairs {
    public static int sol(int n){
        //base case
        if(n==1||n==2){
            return n;
        }
        //choice
//        int fnm1 = sol(n-1);
//
//        //pairs
//        int fnm2 = sol(n-2);
//        int pairWays = (n-1)*fnm2;
//
//        //totalways
//        int totalways = fnm1 +pairWays;
//        return totalways;
        return sol(n-1) +(n-1)*sol(n-2);
    }

    public static void main(String[] args) {
        System.out.println(sol(3));
    }
}
