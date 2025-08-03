import java.lang.reflect.Array;
import java.util.ArrayList;

public class MultiDimensionalArr {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);list.add(2);
        mainList.add(list);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(3);list2.add(4);list2.add(5);
        mainList.add(list2);
        System.out.println(mainList);


        for (int i = 0; i < mainList.size(); i++) {
            ArrayList<Integer> currentList = mainList.get(i);
            for (int j = 0; j < currentList.size(); j++) {
                System.out.print(currentList.get(j)+" ");
            }
            System.out.println();
        }


        ArrayList<ArrayList<Integer>> multiTable = new ArrayList<>();
        ArrayList<Integer> twos = new ArrayList<>();
        ArrayList<Integer> three = new ArrayList<>();
        ArrayList<Integer> five = new ArrayList<>();
        for (int i = 1; i <=5; i++) {
            twos.add(2*i);
            three.add(3*i);
            five.add(5*i);
        }
        multiTable.add(twos);
        multiTable.add(three);
        multiTable.add(five);
        System.out.println(multiTable);
        for (int i = 0; i < multiTable.size(); i++) {
            ArrayList<Integer> currentList = multiTable.get(i);
            for (int j = 0; j < currentList.size(); j++) {
                System.out.print(currentList.get(j)+" ");
            }
            System.out.println();
        }

    }
}
