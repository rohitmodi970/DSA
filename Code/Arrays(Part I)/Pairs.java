public class Pairs {
    public static void pairs(int num[]){
        int tp=0;
        for(int i=0;i<num.length;i++){
            int current = num[i];
            for(int j=i+1;j<num.length;j++){
                System.out.print("("+current+","+num[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total pairs: "+tp);
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10,12};
        pairs(numbers);
    }
}
