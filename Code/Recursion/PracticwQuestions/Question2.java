package PracticwQuestions;

public class Question2 {

    public static void numToStringEng(int n){
        String number []= {"zero","one","two","three","four","five","six","seven","eight","nine"};
        //base
        if(n<=0){
            return;
        }


        int digit = n%10;
        numToStringEng(n/10);
        System.out.print(number[digit]+" ");


    }

    public static void main(String[] args) {
        numToStringEng(2009);
    }
}
