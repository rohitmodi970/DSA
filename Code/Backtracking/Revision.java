public class Revision {
    public static void printNum(int n){
        if(n==0){
            return ;
        }
        printNum(n-1);
        System.out.print(n+" ");

    }
    public static int fact(int n){
        if(n==1 ||n==0){
            return 1;
        }
        System.out.println(n);
        return n*fact(n-1);

    }
    public static int sumOfN(int n){
        if(n==0){
            return 0;
        }
        return n+sumOfN(n-1);
    }
    public static boolean isSorted(int arr[],int i){
        if(arr.length-1 == i){
            return true;
        }
        if (arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr,i+1);
    }
    public static int pow(int x,int n){
        if (n==0){
            return 1;
        }
        return x*pow(x,n-1);
    }
    public static int pow_optimized(int x,int n){
        if (n==0){
            return 1;
        }
        int halfSqu = pow_optimized(x,n/2);
        int square = halfSqu*halfSqu;

        if((n&1)!=0){
            square = x*square;
        }
        return square;
    }
public static int tilingProb(int n){
        if(n==0 ||n==1){
            return 1;
        }
        //kaam
    return tilingProb(n-1)+tilingProb(n-2);
}
public static void removeDuplicate(String str ,int indx, StringBuilder newStr,boolean map[]){
        if (indx == str.length()){
            System.out.println(newStr);
            return;
        }
        //kaam
    char currChar = str.charAt(indx);
        if (map[currChar-'a'] ==true){
            removeDuplicate(str,indx+1,newStr,map);
        }
        else{
            map[currChar - 'a'] =true;
            removeDuplicate(str,indx+1,newStr.append(currChar),map);
        }
}
    public static void main(String[] args) {
        printNum(19);
        System.out.println(fact(5));
        System.out.println("Sum of N natural no.: "+sumOfN(3));
        int arr[] = {1,2,3,4,5};
        System.out.println("Array is sorted in ascending order : "+isSorted(arr,0));
        System.out.println("Power of x ^ n : "+pow(5,3));
        System.out.println("Power of x ^ n : "+pow_optimized(5,3));
        System.out.println("No. Of ways we can place tiles in 2 X n : "+tilingProb(2));
    }


}
