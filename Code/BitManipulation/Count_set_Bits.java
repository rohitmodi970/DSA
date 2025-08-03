public class Count_set_Bits {
    private  static  int solution(int n){
        int count =0;
        while(n>0){
            if((n&1) !=0){ //lsb !=0
                count++;
            }
            n=n>>1;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(solution(16));
    }
}
