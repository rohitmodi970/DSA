import java.util.ArrayList;//to port package to use it
import java.util.Collections;
//or
//import java.util.*;//sata packages jo util ka anndaaar hai
public class Basic {
    public static void main(String[] args) {
        //ArrayList is part of Java Collection Framework
        ArrayList<Integer> list = new ArrayList<>();//angualr bracket(<>) shows what type of data You want to store
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        //Opearations
        //.add -->TC =O(1) to add element in the list
        list.add(8);
        list.add(1);
        list.add(5);
        list.add(9);
        list.add(2);
        list.add(6);
        System.out.println(list);
        //.get  -->TC =O(1) to get element in the list
        int element = list.get(1);
        System.out.println(element);

        //.remove(delete)  -->TC =O(n) to delete/remove element in the list
        list.remove(2);
        System.out.println(list);

        //.set  -->TC =O(n) to set/update element in the list
            list.set(2,10);//at index 2 update with value 10
        System.out.println(list);

        //contains -->TC =O(n) to find element in the list returns true or false
        System.out.println(list.contains(4));
        System.out.println(list.contains(6));

        //.size()
        System.out.println(list.size());

        //print the arrayList
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i)+" ");
        }
        System.out.println();
        System.out.println(list);
//        Collections.sort(list);
        Collections.sort(list,Collections.reverseOrder());//descending order
        System.out.println(list);

    }
}
