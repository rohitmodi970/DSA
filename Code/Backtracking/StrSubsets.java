public class StrSubsets {
    public static void fimdSubsets(String str, String ans , int i){
        //base case
if (i==str.length()){
    if (ans == ""){
        System.out.println("Null");
    }
    else{
        System.out.println(ans);
    }

    return;
}
        //recursion
        //yes choice
        fimdSubsets(str,ans+str.charAt(i),i+1);
        //No choice
        fimdSubsets(str,ans,i+1);
    }

    public static void main(String[] args) {
        fimdSubsets("ab","",0);
        String str = "RKM";
    }
}
