package PracticwQuestions;

public class Question4 {
    public static int contiguousSubstrings(String str,int i,int j,int count){
        //base case
        if(str.length() ==i ){
            return count;
        }
        System.out.println(str.substring(i,j));
        String sub = str.substring(i, j);
            if (sub.charAt(0) == sub.charAt(sub.length() - 1)){
                count  ++;
            }

        int nextI = i;
        if (str.length()==j ){
            j=i+1;
            nextI = i+1;
        }
        return contiguousSubstrings(str,nextI,j+1,count);

    }

    public static void main(String[] args) {
       int count = contiguousSubstrings("abcab",0,1,0);
        System.out.println("Total subString where first and last char is equal : "+count);
//        System.out.println();


    }
}
