public class MergeSort {
    public static void printArr(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void mergeSort(int arr[],int si,int ei){
        //base
        if (si>=ei){
            return;
        }
        //kaam
        int mid = si+(ei-si)/2;
        mergeSort(arr,si,mid);//left part
        mergeSort(arr,mid+1,ei);//right part
        merge(arr,si,mid,ei);
    }
    public static void merge(int arr[],int si,int mid,int ei){
        //left(0,3) =4(total length) , right(4,6)=3(total length) ->6-0+1(+1 for 0th index bhi hai ) = 7 or ei-si+1 = total length
        int temp[] = new int[ei-si+1];
        int i=si;//iterator for left part
        int j=mid+1;//iterator for right part
        int k=0;////iterator for temp arr
        while(i<=mid && j<=ei){
            if (arr[i]<arr[j]){
                temp[k] = arr[i];
                i++;
//                k++;
            }
            else {
                temp[k] = arr[j++];
//                j++;
//                k++;
            }
            k++;
        }
        //left part for remaining element
        while(i<=mid){
                temp[k++] = arr[i++];
//                i++;
//                k++;
        }
        //right part for remaining element
        while(j<=ei){
            temp[k++] = arr[j++];
//            j++;
//            k++;
        }
        //copy temp to original arr
        for (k=0,i=si;k<temp.length;k++,i++){
            arr[i] = temp[k];
        }

    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        printArr(arr);
        mergeSort(arr,0,arr.length-1);
        System.out.println();
        printArr(arr);
    }
}

