import java.util.Scanner;

public class Pract{
    public static void main(String[] args) {
        //q1
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int num = sc.nextInt();
        // String str = num>0? "Positive" :"Negative";
        // System.out.println("The number is "+str);

        //q2
        // double temp = 103.5f;
        // String result = temp>100.0f? "Fever" :"No fever";
        // System.out.println("Rohit has "+result);

        //q3
        // System.out.println("Enter day number: ");
        // int num = sc.nextInt();
        // switch (num) {
        //     case 1:
        //         System.out.println("Sunday");
        //         break;
        //     case 2:
        //     System.out.println("Monday");
        //         break;
        //     case 3:
        //     System.out.println("Tuesday");
        //         break;
        //     case 4:
        //     System.out.println("Wednesday");
        //         break;
        //     case 5:
        //     System.out.println("Thursday");
        //         break;
        //     case 6:
        //     System.out.println("Friday");
        //         break;
        //     case 7:
        //     System.out.println("Saturday");
        //         break;
        
        //     default:
        //     System.out.println("Byyyy");
        //         break;
        // }
        //q4
        //false 63

        //q5
        System.out.println("Enter year: ");
        int year = sc.nextInt();
        
        boolean x = (year%4)==0;
        boolean y = (year%100) !=0;
        boolean z = ((year%100==0)&&(year%400==0));
        if (x&&(y || z)) {
            System.out.println(year+" is a leap year ");
        }
        else{
            System.out.println(year+" is not a leap year ");

        }
    }
}