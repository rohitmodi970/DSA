public class Gridprob {
    public static int gridWays(int i,int j, int n , int m){
        //base case
        if(i==n-1 && i== m-1){//condn for last cell
            return 1;
        }else if(i==n || j==m){//boundary cross condn
            return 0;
        }
        int w1 = gridWays(i+1,j,n,m);
        int w2 = gridWays(i,j+1,n,m);
        return w1 +w2;
    }
    public static int fact(int x){
        if((x) ==0){
            return 1;
        }
        return x*fact(x-1);
    }
    //factorial method --permutation method
    public  static int gridWays_using_fact(int n,int m){
        int ways = fact(n-1 +m-1)/(fact(n-1) *fact(m-1));
        return ways;
    }
    public static void main(String[] args) {
        int n=3,m=3;
        System.out.println(gridWays(0,0,n,m));
        System.out.println(gridWays_using_fact(n,m));
    }
}
