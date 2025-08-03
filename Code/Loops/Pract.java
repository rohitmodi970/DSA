import java.util.Scanner;

public class Pract {
    public static void main(String[] args) {
        //q1
        // 2 times

        //q2
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter set integers: ");
        // System.out.print("Start:  ");
        // int s = sc.nextInt();
        // System.out.print("\n End: ");
        // int e = sc.nextInt();
        // int sum_even =0;
        // int sum_odd =0;
        // while (s<=e) {
        //     if (s%2==0) {
        //         sum_even+=s;
        //     }
        //     else{
        //         sum_odd+=s;
        //     }
        //     s++;
        // }
        // System.out.println("The sum of even numbers: "+sum_even);
        // System.out.println("The sum of odd numbers: "+sum_odd);

        //q3
        // System.out.println("Enter number: ");
        // int num = sc.nextInt();
        // int fact=1;
        // for(int i=1;i<=num;i++){
        //     fact *=i;
        // }
        // System.out.println("The factorial of "+num+" is : "+fact);

        //q4
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(num+" X "+i+" = "+(num*i));
        }
    }
}
