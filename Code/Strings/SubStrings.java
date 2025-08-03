public class SubStrings {
    public static void subString(String str , int si, int ei){
        String subStr = "";
        for(int i=si;i<ei;i++){
            subStr+=str.charAt(i);
        }
        System.out.println("The sub strings : "+subStr);
    }
    public static void main(String[] args) {
        String str = "HelloWorld";
        subString(str, 1, 4);
        //inbuilt function
        System.out.println("By in-built funct:" +str.substring(3,6));
        
    }
}
