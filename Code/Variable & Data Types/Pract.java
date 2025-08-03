import java.util.Scanner;

public class Pract {
    public static void main(String[] args) {
        //q1
        // Inaprogram,input3numbers:A,BandC.Youhavetooutputtheaverageofthese 3 numbers.(Hint : Average of N numbers is sum of those numbers divided by N
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter three numbers: ");
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        // int avg = (a+b+c)/3;
        // System.out.println("The avg of 3 no.'s :"+avg);
        // q2
        // System.out.println("Enter the side: ");
        // int s = sc.nextInt();
        // int area = (s*s);
        // System.out.println("The area of square :"+area);
        //q3
        System.out.println("Enter the cost of a pencil: ");
        float pencil = sc.nextFloat();
        System.out.println("Enter the cost of a pen: ");
        float pen = sc.nextFloat();
        System.out.println("Enter the cost of a Eraser: ");
        float eraser = sc.nextFloat();
        float total_cost = pencil + pen + eraser;
        System.out.println("Total cost of three items is  :"+ total_cost);
        float tax = total_cost * 0.18f;
        System.out.println("Total cost of three items including 18% gst tax  :"+ (total_cost +tax));
        //q5
        int $ = 7;
        System.out.println($);
        // No, the statement will not give any error.NamesofvariablesarecalledidentifiersinJava.Identifierrulesays,identifierscanstartwithany alphabet or underscore (“_”) or dollar (“$”).According to the rule the given variable name is a valid identifier.
    }
}
