public class SelectionSort {
    public static void selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){//count the turns
            int minPos = i;
            for(int j=i+1;j<arr.length;j++){
                // if (arr[minPos] <arr[j]) {//for decreasing order
                //     minPos =j;
                // }
                if (arr[minPos] >arr[j]) {
                    minPos =j;
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int nums[] = {1,4,2,3,5};
        printArr(nums);
        selectionSort(nums);
        printArr(nums);
    }
}
