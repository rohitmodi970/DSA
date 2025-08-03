package PracticwQuestions;

public class Question3 {
    public static int strLength(String str){
        if(str.length() ==0){
            return  0;
        }
        return strLength(str.substring(1)) +1;
    }

    public static void main(String[] args) {
        String str = "rkm";
        System.out.println(strLength(str));
    }
}
