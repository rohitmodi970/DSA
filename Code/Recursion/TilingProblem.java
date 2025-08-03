public class TilingProblem {
    public static int tilingSol(int n){//2 X n (floor size)
        //base case
        if(n==0 || n==1){
            return 1;
        }
        //kaam
        //vertical choice
        int fnm1 = tilingSol(n-1);

        //horizontal Tiles
        int fnm2 = tilingSol(n-2);
        int totalWays = fnm1 +fnm2;
        return totalWays;

    }
    public static void main(String[] args) {
        System.out.println(tilingSol(5));


    }
}
