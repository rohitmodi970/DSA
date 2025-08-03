public class OPPSconstructor {
    public static void main(String[] args) {
        Student S2 = new Student();
        Student s1 = new Student("RKM");
        Student s3  = new Student(123);
        System.out.println(s1.name);


//        //copy-constructor or shallow copy constructor
//        Student s4 = new Student(123);
//        s4.name = "RKM";
//        s4.marks[0] = 90;
//        s4.marks[1] = 95;
//        s4.marks[2] = 100;
//    for(int i=0;i<3;i++){
//        System.out.print(s4.marks[i]+" ");
//    }
//        Student s5 = new Student(s4);
//         s5.marks[0] = 89;//it will change bcoz it was referenced
//        for(int i=0;i<3;i++){
//            System.out.print(s5.marks[i]+" ");
//        }
//    }

        //copy-constructor or deep copy  constructor
        Student s4 = new Student(123);
        s4.name = "RKM";
        s4.marks[0] = 90;
        s4.marks[1] = 95;
        s4.marks[2] = 100;
    for(int i=0;i<3;i++){
        System.out.print(s4.marks[i]+" ");
    }
        Student s5 = new Student(s4);
         s5.marks[0] = 89;//it will not change bcoz it was deep copied
        for(int i=0;i<3;i++){
            System.out.print(s5.marks[i]+" ");
        }
    }
}
class Student{
    String name;
    int roll;
    int marks[];
    //default constructor called by java its empty

    Student(){

    }
//non parameterized
//    Student(){
//        System.out.println("Constructor is called...");
//    }
    //Parameterized
    Student(String str){
        this.name = str;
    }
    Student(int roll){
        marks = new int[3];
        this.roll =roll;
    }

//    //Shallow copy-constructor
//    Student(Student s1){
//        this.name = s1.name;
//        this.roll = s1.roll;
//        this.marks = s1.marks;
//
//    }

    //Deep copy-constructor
    Student(Student s1){
        this.name = s1.name;
        this.roll = s1.roll;
        marks = new int[3];
        for(int i=0;i<marks.length;i++){
            this.marks[i] = s1.marks[i];
        }

    }
}
