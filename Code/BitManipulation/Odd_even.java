public class Odd_even{
    public static void OddorEven(int n){
        int bitMask =1;
        if ((n&bitMask) == 0) {
            //even
            System.out.println(n+" is Even Number");
        }else{
            System.out.println(n+" is odd Number");
        }
    }
    public static void main(String[] args) {
        OddorEven(3);
        OddorEven(13);
        OddorEven(10);
    }
}