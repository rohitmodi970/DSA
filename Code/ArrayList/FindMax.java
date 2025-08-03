import java.util.ArrayList;
import java.util.Arrays;

public class FindMax {
    public static void findMaxnum(ArrayList<Integer> num){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < num.size(); i++) {
            if (max<num.get(i)){
                max = num.get(i);
            }
        }
        System.out.println("Max element : "+max);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(6);
        list.add(5);
        list.add(8);
        list.add(9);
        list.add(24);
        list.add(21);
        findMaxnum(list);
    }
}
