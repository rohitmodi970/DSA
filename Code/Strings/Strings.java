import java.util.Scanner;

public class Strings{
    public static void printLetters(String str){
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
    }
    public static void main(String[] args) {
        // char arr[] = {'a','b','c','d'};
        // String str = "abcd";
        // String str2 = new String("ABCD");

        // Scanner sc = new Scanner(System.in);
        // String name2 = sc.nextLine();
        // System.out.println("Your full name : ");
        // System.out.println(name2);

        // System.out.println(name2.length());

        //concatenation
        String firstName = "Rohit";
        String lastName = "Modi";

        String FullName = firstName + " " + lastName;//adding of  strings including space
        System.out.println(FullName);
        System.out.println("hii "+FullName);//its also concatenation
        printLetters(FullName);
    }
}