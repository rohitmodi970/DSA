import java.security.PublicKey;
import java.util.Scanner;

public class Pract{

    public static void avg(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int b = sc.nextInt();
        System.out.println("Enter 3rd  number: ");
        int c = sc.nextInt();
        System.out.println("The average of given three numbers is: "+((a+b+c)/3));
    }

    public static boolean isEven(int n){
        return n%2==0? true: false;
    }

    public static void printEven(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            if (isEven(i)) {
                System.out.print(i+" ");
            }
        }
    }
    public static void isPalindrome(int n){
        int num =n;
        int rev=0;
        
        while (n>0) {
            int lstdigit = n%10;
            rev = rev*10 +lstdigit;
            n=n/10;
        }
        if (num==rev) {
            System.out.println(num+" is a palindrome number");
        }
        else{
            System.out.println(num+" is not a palindrome number");

        }
    }

    public static void inbuiltMathfun(){
        System.out.println(Math.min(5, 7));
        System.out.println(Math.max(5, 7));
        System.out.println(Math.sqrt(9));
        System.out.println(Math.pow(9,2));
        avg();
        System.out.println(Math.abs(-10));
    }
    
    public static void sum_of_int(int n){
        int sum =0;
        while (n>0) {
            int lastdgt = n%10;
            sum+=lastdgt;
            n=n/10;
        }
        System.out.println("The sum of given integer is "+sum);
    }

    public static void main(String[] args) {
        // avg();
        // System.out.println(isEven(2));
        // printEven();
        // isPalindrome(321);
        inbuiltMathfun();
    }
}