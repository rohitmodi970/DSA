package PracticeQuestions;

public class Question1 {
    public static void stringMergeSort(String arr[] ,int si,int ei){
        //base case
        if (si>=ei){
            return;
        }
        //kamm
        int mid = si+(ei-si)/2;
        stringMergeSort(arr,si,mid);
        stringMergeSort(arr,mid+1,ei);
        stringMerge(arr,si,mid,ei);

    }
    public static void stringMerge(String arr[] , int si,int mid,int ei){
        int i=si,j=mid+1,k=0;
        String temp[] = new String[ei-si+1];
        while (i<=mid&&j<=ei){
            if (toCompare(arr[i],arr[j])){
                temp[k] = arr[i];
                k++;i++;
            }else{
                temp[k] = arr[j];
                k++;j++;
            }
        }
        while (i<=mid){
            temp[k] = arr[i];
            k++;i++;
        }
        while (j<=ei){
            temp[k] = arr[j];
            k++;j++;
        }
        for (i = si,k=0;  i< temp.length; i++,k++) {
            arr[i] = temp[k];
        }
    }
    public static boolean toCompare(String s1 , String s2){
        if (s1.compareTo(s2)<0){
            return true;
        }
            return false;

    }

    public static void main(String[] args) {
        String str = "RKM";
        String str1 = "ABC";
        System.out.println(str.compareTo(str1));
        String arr[] = {"sun","earth","mars","mercury"};
        stringMergeSort(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
