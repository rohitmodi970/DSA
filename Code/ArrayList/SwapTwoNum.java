import java.util.ArrayList;
import java.util.Arrays;

public class SwapTwoNum {
    public static void swap(ArrayList<Integer> arr,int idx1,int idx2){
        int temp = arr.get(idx1);
        arr.set(idx1,arr.get(idx2));
        arr.set(idx2,temp);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println("Before Swapping: "+list);
        swap(list,0,3);
        System.out.println("After Swapping: "+list);
    }
}
