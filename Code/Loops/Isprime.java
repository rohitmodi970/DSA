import java.util.Scanner;
import java.lang.Math;
public class Isprime{
    public static void main(String[] args) {
        boolean isPrime = true;
        System.out.println("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n==2) {
            System.out.println(n+" is Prime");
        }
        else{

            for(int i =2; i<=Math.sqrt(n);i++){
                if (n%i==0) {
                    isPrime = false;
                }
            }
            if (isPrime) {
                System.out.println(n+" is Prime");
            }
            else{
                System.out.println(n+" is not Prime");
            }
        }
    }
}