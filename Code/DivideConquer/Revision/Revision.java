package Revision;

public class Revision {
    public static void mergrSort(int arr[],int startIndx,int endIndx){
        if (startIndx>=endIndx) return;

            int n = arr.length;
            int midIndx = startIndx+(endIndx-startIndx)/2;
            mergrSort(arr,0,midIndx);
            mergrSort(arr,midIndx+1,endIndx);
            merge(arr,startIndx,endIndx,midIndx);



    }
    public static void merge(int arr[],int si,int ei,int mid){
        int i = si,j=mid+1,k=0;
        int temp[] = new int[ei-si+1];
        while (i<=mid &&j<=ei){
            if (arr[i]<arr[j]){
                temp[k] = arr[i];
                k++;i++;
            }else {
                temp[k] =arr[j];
                j++;k++;
            }

        }
        while (i<=mid ){
            temp[k] = arr[i];
            k++;i++;
        }
        while (j<=ei){
            temp[k] =arr[j];
            j++;k++;
        }
        for (k = 0,i=si; k < temp.length; k++,i++) {
            arr[i] = temp[k];
        }
    }
    public static void main(String[] args) {
        int arr[] = {9,4,2,6,1,8};
        mergrSort(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
}
