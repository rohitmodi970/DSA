import java.util.Arrays;
public class temp {
    public static void reverse(int arr[]){
        int newArr[] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            newArr[ arr.length -i-1] = arr[i];

        }
        System.out.println(Arrays.toString(newArr));

    }
    public static void pairsInArr(int num[]){
        int n =0;
        int tp=0;
        while(n<num.length){
            for(int i=n+1;i<num.length; i++){
                System.out.print("( "+num[n]+","+num[i]+" )");
                tp++;
            }
            System.out.println();
            n++;
        }
        System.out.println("Total no. of pairs "+tp);
    }
    public static void SubArr(int num[]) {
        for (int i = 0; i < num.length; i++) {
            int start = i;
            for (int j = 0; j < num.length; j++) {
                int end = j;
                for (int k = start; k <=end; k++) {
                    System.out.print(num[k] + " ");
                }
                System.out.print(" | ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int a = 10;
        int b = ++a;

        
        System.out.println("a: " + a); 
        System.out.println("b: " + b);
        int newArr[] = {1,2,3,4,5,6,7,8};
        reverse(newArr);
        pairsInArr(newArr);
        SubArr(newArr);
    }
}
