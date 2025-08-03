import java.util.Arrays;

public class Question4 {
    public static void Solution4(String str1 , String str2){
        char arrayChar1[] = str1.toCharArray();
        char arrayChar2[] = str2.toCharArray();
        Arrays.sort(arrayChar1);
        Arrays.sort(arrayChar2);
        if (Arrays.equals(arrayChar1, arrayChar2)) {
            System.out.println("The given two strings are Anagrams");
        } else {
            System.out.println("The given two strings are not Anagrams");
        }

    }
    public static void main(String[] args) {
        Solution4("race", "care");
    }
}
