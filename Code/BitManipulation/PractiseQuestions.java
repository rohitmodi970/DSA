public class PractiseQuestions {
    private static int Q1(int x){
        return x ^x;
    }
    private static void Q2Swap(int a,int b){
        System.out.println("Before swap: a = "+a+" and b = "+b);
        a=a^b;
        b=b^a;
        a = a^b;
        System.out.println("After swap: a = "+a+" and b = "+b);
    }
    private static int AddByone(int x){
        return -~x;
    }

    public static void main(String[] args) {
        System.out.println(Q1(5));
        Q2Swap(4,8);
        int x = 5;
        System.out.println(x+" + "+1+" is "+AddByone(x));

        //q4
        for(char ch = 'A'; ch<='Z';ch++){
            System.out.print((char)(ch | ' '));
        }
    }
}
