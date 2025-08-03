public class BubbleSort{
    public static void bubblesort(int nums[]){
        int n = nums.length;
        for(int i = 0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if (nums[j]>nums[j+1]) {
                    int temp;
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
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
        bubblesort(nums);
        printArr(nums);
    }
}