//boilerplate code

import java.util.Scanner;

public class JavaBasics{
    public static void main(String[] args) {
        System.out.print("Hello World!\n");
        System.out.println("Hello World!");
        Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = a + b;
        // int prod = a * b;
        // System.out.println("The sum of a & b: "+sum);
        // System.out.println("The sum of a & b: "+prod);
        
        float r = sc.nextFloat();
        float area = 3.14f *r*r;
        System.out.println("The are of a circle : "+area);

    }
}