public class Problems {
    public static int fibonnaci(int n){
        if(n==0 || n==1) return n;
        int fib_n_1 = fibonnaci(n-1);
        int fib_n_2 = fibonnaci(n-2);
        int fib_n = fib_n_2 +fib_n_1;
        return fib_n;
    }
    public static boolean isSorted( int arr[], int i){
        if(arr.length-1 == i){
            return true;
        }
        if(arr[i]>arr[i+1]){
                return false;
        }

        return isSorted(arr,i+1);
    }
    public static int first_occurence(int arr[], int key,int i){
        if(arr.length == i){
            return -1;
        }
        if(arr[i] == key){//if key found in we return index (its 1st occurence )
            return i;
        }

        return first_occurence(arr,key,i+1);

    }
    public static int last_occurence(int arr[], int key,int i){

        if(arr.length == i){
            return -1;
        }
        int isFound = last_occurence(arr,key,i+1);

//        if(isFound !=-1){
//            return isFound;
//        }
//        if(arr[i] == key){//if key found in we return index (its 1st occurence )
//            return i;
//        }
            //or
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;

    }
    public static int pow(int x,int n){
        if(n==0){
            return 1;
        }
        int xnm1 = pow(x,n-1);
        int xn = x*xnm1;
        return xn;
//        return x*pow(x,n-1);
    }
    public static int pow_optimized(int a, int n){
        if(n==0){
            return 1;
        }

//        int halfPoweSq = pow_optimized(a,n/2)*pow_optimized(a,n/2);//for this is O(n)
        int halfPower =  pow_optimized(a,n/2);//O(logn)
        int halfPoweSq =halfPower*halfPower;

        //n is odd
        int bitMask = 1;
        if((n&bitMask)!=0){
            halfPoweSq = a*halfPoweSq;
        }
        return halfPoweSq;
    }

    public static void main(String[] args) {
        System.out.println(fibonnaci(5));
        int arr[] ={1};
        System.out.println("Is Sorted: "+isSorted(arr,0));
        int arr1[] = {8,3,4,5,7,5,6};
        System.out.println( first_occurence(arr1,6,0));
        System.out.println( last_occurence(arr1,5,0));
        System.out.println(pow(2,1030));
        System.out.println(pow_optimized(2,1030));

    }
}
