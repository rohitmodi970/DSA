// import java.util.*;
public class LargestNum {
    public static int getlargest(int num[]){
        int largest = Integer.MIN_VALUE;//-infinity
        int smallest = Integer.MAX_VALUE;//+infinity
        for(int i=0;i<num.length;i++){
            if (largest<num[i]) {
                largest =num[i];

            }
            if (smallest>num[i]) {
                smallest =num[i];
            }
        }
        System.out.println("The smallest value is :"+smallest);
        return largest;
    }
    public static void main(String[] args) {
        int number[] = {1,2,6,3,5};
        System.out.println("The largest value is :"+getlargest(number));
    }
}
