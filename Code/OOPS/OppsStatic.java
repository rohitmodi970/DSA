import java.util.Stack;

public class OppsStatic {
    public static void main(String[] args) {
            Students s1 = new Students();
            s1.schoolName = "DPS";
        Students s2 = new Students();
        System.out.println(s2.schoolName);

        Students s3 = new Students();
        s3.schoolName = "XYZ";//it will also update the schoolname of s1
        System.out.println(s1.schoolName);


    }
}

class Students {
    String name;
    int roll;
    static int returnPercentage(int math, int phy,int chem){
        return (math+phy+chem)/3;
    }

    static String schoolName;

    void setName(String name){
        this.name = name;

    }
    String getname(){
        return this.name;
    }
}