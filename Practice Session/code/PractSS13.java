import java.util.Arrays;

public class PractSS13 {
    public static int countLowerVowel(String str){
        int count =0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' ||str.charAt(i) == 'i' || str.charAt(i) == 'o' ||str.charAt(i) == 'u') count++;
        }
        return count;
    }
    public static boolean anagrams(String str1 , String str2){
        char c1[] = str1.toCharArray();
        char c2[] = str2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1,c2);
    }
    public static void main(String[] args) {
        String s1 = "Rohit Kumar Modi A";
        System.out.println("Number of lower case vowels in s1 : "+countLowerVowel(s1));

        String str1 = "atq";
        String str2 = "ate";
        System.out.println(anagrams(str1,str2));

         String strr1 = new String("Yash");//String object->heap Memory
         String strr2 = "Yash"; //String literal -> string pool
        System.out.println(strr1 == strr2);
        strr1 = strr1.intern(); //str1 heap -> string pool
        System.out.println(strr1 == strr1);


    }
}
