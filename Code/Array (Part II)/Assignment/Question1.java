public class Question1{
    public static boolean q1(int num[]){
        for(int i=0;i<num.length;i++){
            for(int j=i+1;j<num.length;j++){
                if (num[i]==num[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int numbers[]= {1,2,3,1};
        // int numbers[]= {1,2,3,4};
        System.out.println("Is some valus appears more than 1: "+q1(numbers));
    }
}