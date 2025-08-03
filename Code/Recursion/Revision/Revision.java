package Revision;

public class Revision {
    public static void printNnumbesrs(int n){
        if(n==1) {
            System.out.print(n + " ");
            return;
        }
        System.out.print(n+" ");
        printNnumbesrs(n-1);

    }
    public static int printFactorial(int n){
        if(n==0 || n==1){
            return 1;
        }

        return n*(printFactorial(n-1));
    }
public static int sumNnatual(int n){
        if(n==1){
            return n;
        }
        return (n+sumNnatual(n-1));
}
 public static int fibbo(int n){
        if(n==0||n==1){
            return n;
        }
        return fibbo(n-1) + fibbo(n-2);
 }
 public static boolean iSorted(int arr[] , int i){
        if(arr.length -1 == i){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return iSorted(arr,i+1) ;
 }
 public static int firstOccur(int arr[],int key,int i){
        if (arr.length ==i){
            return -1;
        }
      if (key == arr[i]){
          return i;
      }
      return firstOccur(arr,key,i+1);
 }
 public static int lastOccur(int arr[],int key ,int i){
     if (arr.length ==i){
         return -1;
     }
     int isFound = lastOccur(arr,key,i+1);
     if (key == arr[i] && isFound==-1){
         return i;
     }
     return isFound;
 }
 public static int powerN(int x,int n){
        if(n==1) return x;
        return x*powerN(x,n-1);
 }
 public static int powernOptimized(int x,int n){
        if(n==1) return x;
        int halfSqu = powernOptimized(x,n/2) ;
        int square = halfSqu*halfSqu;
        if( (n&1)!=0) {
            square = x*halfSqu;
        }
        return  square;
 }
    public static void main(String[] args) {
        printNnumbesrs(5);
        System.out.println(printFactorial(5));
        System.out.println(sumNnatual(3));
        System.out.println(fibbo(5));
        int arr [] = {1,6,6,4,5,6};
        System.out.println(iSorted(arr,0));
        System.out.println(firstOccur(arr,7,0));
        System.out.println(lastOccur(arr,6,0));
        System.out.println(powerN(5,3));
        System.out.println(powernOptimized(5,3));
    }
}
