public class PrintNumbers {
    public static void printnumDec(int n){
        if(n==1) {
            System.out.print(n);
            return;
        }
        System.out.print(n+" ");
        printnumDec(n-1);
    }
    //increasing order
    public static void printNumInc(int n){
        if(n==1) {
            System.out.print(n+" ");
            return;
        }
        printNumInc(n-1);
        System.out.print(n+" ");

    }
    public static void main(String[] args) {
//        printnumDec(10);
        printNumInc(10);
    }
}
