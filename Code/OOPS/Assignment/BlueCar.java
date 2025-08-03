package Assignment;


abstract class Car{
    static{
        System.out.print("1");
    }
    public Car(String name) {
        super();
        System.out.print("2");
    }

    {
        System.out.print("3");
    }
}

public class BlueCar extends Car {
    {
        System.out.print("4");

    }
     public BlueCar() {
        super("blue");
        System.out.print("5");
    }

     public static void main(String[] gears) {
         new BlueCar();
     }
}
//Theclassisloadedfirst,with the static
// initialization
// blockcalledand1isoutputtedfirst.WhentheBlueCariscreatedinthemain()method,
// thesuperclassinitializationhappensfirst.
// Theinstanceinitializationblocksareexecutedbeforetheconstructor,
// so32isoutputtednext.Finally,theclassisloadedwiththeinstance
// initializationblocksagainbeingcalledbeforetheconstructor,outputting45.
// Theresultisthat13245
// is printed, making Option C the correct answer.rohitkumar970ss@gmail.com