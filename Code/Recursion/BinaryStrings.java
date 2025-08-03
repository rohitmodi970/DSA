public class BinaryStrings {
    public static void printBinStrgs(int n,int lastPlace,String str){
        //base case
        if(n==0) {
            System.out.println(str);
            return;
        }
//        if(lastPlace ==0){//agar 0 huua tohh hum ekk ko bhi baith saka hai ott 0 ko bhi
//            //sit 0 on char n
//            printBinStrgs(n-1,0,str.append("0"));
//            printBinStrgs(n-1,0,str.append("1"));
//
//        }
//        else{//gar lastPlace pa 1 huua tohh sirf hum 0 ko hii baitha pauuga
//            printBinStrgs(n-1,0,str.append("0"));
//        }
        //or
        // 0 ko tohh haarr bar baitha na hii hai haarr barr
        printBinStrgs(n-1,0,str+"0");
        //agar last place pa 0 huua tohh ekk ko baitha doo
        if (lastPlace ==0){
            printBinStrgs(n-1,1,str+"1");
        }

    }

    public static void main(String[] args) {
        printBinStrgs(3,0,"");
    }
}
