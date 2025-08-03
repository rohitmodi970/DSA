package PracticeQuestions;

public class Question3 {
    //approach 1 TC -O(n^2)
     public static void inversionCount(int arr[]){
         int InvCount =0;
         for (int i = 0; i < arr.length; i++) {
             for (int j = i+1; j < arr.length; j++) {
                 if (arr[i]>arr[j] ){
                     InvCount++;
                 }
             }

         }
         System.out.println("THe inversion count : "+InvCount);
     }
     //approach2
    public static int merge(int arr[], int si,int mid,int ei){
         int i=si,j=mid+1,k=0;
        int invCount =0;
         int temp[] = new int[ei-si+1];
         while (i<=mid && j<=ei){
             if (arr[i]<=arr[j]){
                 temp[k] = arr[i];
                 k++;i++;
             }else{
                 temp[k] = arr[j];
                 invCount+=(mid-i+1);
                 k++;
                 j++;
             }
         }
         while (i<=mid){
             temp[k] = arr[i];
             k++;i++;
         }
         while (j<=ei){
             temp[k] = arr[j];
             k++;
             j++;
         }
         for(i=si,k=0;i<=ei;i++,k++){
             arr[i] = temp[k];
         }
         return invCount;
    }
    public static int mergeSort(int arr[],int si,int ei){
        int invCount =0;
        if (si<ei){
            int mid = si+(ei-si)/2;
            invCount += mergeSort(arr,si,mid);
            invCount +=mergeSort(arr,mid+1,ei);
            invCount +=merge(arr,si,mid,ei);
        }

        return invCount;
    }
     public static void getInversion(int arr[]){
         int inversionCount = mergeSort(arr,0,arr.length-1);
         System.out.println("THe inversion count : "+inversionCount);
     }

    public static void main(String[] args) {
         int arr[] = {2,4,1,3,6};
        getInversion(arr);
    }
}
