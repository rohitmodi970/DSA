import com.sun.jdi.InconsistentDebugInfoException;

public class DuplicateStr {
    public static void removeDuplicate(String str, int idx,StringBuilder newStr,boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        //kaam
        char currCar = str.charAt(idx);

        if (map[currCar - 'a'] ==true){
            //duplicate
            removeDuplicate(str,idx+1,newStr,map);

        }else{
            map[currCar - 'a'] = true;
            removeDuplicate(str,idx+1,newStr.append(currCar),map);
        }

    }
    public static void main(String[] args) {
        String str = "rohitkumarss";
        removeDuplicate(str,0,new StringBuilder(""),new boolean[26]);
    }

}

