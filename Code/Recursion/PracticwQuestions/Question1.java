package PracticwQuestions;

public class Question1 {
    public static void allOccurKeyIndx(int arr[],int key,int i){
        if(arr.length ==i){
            return;
        }
        if(arr[i] ==key){
            System.out.println(i+" ");
        }
        allOccurKeyIndx(arr,key,i+1);

    }

    public static void main(String[] args) {
        int arr[] = {3,2,4,5,6,2,7,2,2};
          allOccurKeyIndx(arr,2,0);

    }
}
