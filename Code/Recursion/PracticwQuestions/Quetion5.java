package PracticwQuestions;

public class Quetion5 {
    public static void towerOfHanoi(int n , String src , String helper , String destn){
        if (n==1){
            System.out.println("Transfer disk "+n+" from "+src+" to "+destn);
            return;
        }
        towerOfHanoi(n-1,src,destn,helper);
        System.out.println("Transfer disk "+n+" from "+src+" to "+destn);
        towerOfHanoi(n-1,helper,src,destn);

    }
    public static void main(String[] args) {
        towerOfHanoi(3,"S","H","D");
    }
}
