public class revision {
    public static int LinearSearch(int[] nums, int n) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == n) {
                return i;
            }
        }
        return -1;
    }

    public static void LargestNum(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (largest < nums[i]) {
                largest = nums[i];
            }
            if (smallest > nums[i]) {
                smallest = nums[i];
            }

        }
        System.out.println("The largest number in given array; " + largest);
        System.out.println("The smallest number in given array; " + smallest);

    }

    public static int BinarySearch(int[] nums, int n) {
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] == n) {
                return mid;
            }
            if (nums[mid] > n) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public static void ReverseArr(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];

            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void pairs(int num[]) {
        int tp = 0;
        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                System.out.print("(" + num[i] + "," + num[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total no. of pairs : " + tp);
    }

    public static void subArray(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(nums[k] + " ");
                }
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    public static void subArraySum(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    System.out.print(nums[k] + " ");
                    sum += nums[k];
                }
                System.out.print("(Sum = " + sum + ")");
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    public static void maxSubArraySum(int nums[]) {
        int maxsubArrSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    System.out.print(nums[k] + " ");
                    sum += nums[k];
                }
                if (sum > maxsubArrSum) {
                    maxsubArrSum = sum;
                }
                System.out.print("(Sum = " + sum + ")");
                System.out.print(" | ");
            }
            System.out.println();
        }
        System.out.println("Max of sub array sum : " + maxsubArrSum);
    }

    public static void prefixMaxSubArraySum(int nums[]) {
        int maxsubArrSum = Integer.MIN_VALUE;
        int prefix[] = new int[nums.length];

        // prefix sum
        prefix[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int currSum = (i == 0 ? prefix[j] : prefix[j] - prefix[i - 1]);
                // for(int k=i;k<=j;k++){
                // System.out.print(nums[k]+" ");
                // sum +=nums[k];
                // }

                if (currSum > maxsubArrSum) {
                    maxsubArrSum = currSum;
                }
                System.out.print("(Sum = " + currSum + ")");
                System.out.print(" | ");
            }
            System.out.println();
        }
        System.out.println("Max of sub array sum : " + maxsubArrSum);
    }

    public static void MaxSubarrayySumBykadanes(int nums[]) {
        int currSum = 0;
        int maxSubArrSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            currSum = currSum + nums[i];
            currSum = currSum < 0 ? 0 : currSum;
            maxSubArrSum = currSum > maxSubArrSum ? currSum : maxSubArrSum;

        }
        System.out.println("Max of sub array sum : " + maxSubArrSum);
    }

    public static void trappedRainWater(int nums[]) {
        int leftMax[] = new int[nums.length];
        int rightMax[] = new int[nums.length];

        leftMax[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            leftMax[i] = nums[i] > leftMax[i - 1] ? nums[i] : leftMax[i - 1];
        }
        rightMax[nums.length - 1] = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0; i--) {
            rightMax[i] = nums[i] > rightMax[i + 1] ? nums[i] : rightMax[i + 1];
        }
        // for (int i = 0; i < rightMax.length; i++) {
        // System.out.print(leftMax[i]);
        // }
        // System.out.println();
        // for (int i = 0; i < rightMax.length; i++) {
        // System.out.print(rightMax[i]);
        // }
        // System.out.println();
        //
        int trappedRainWaterSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            trappedRainWaterSum += (waterLevel - nums[i]) * 1;
        }
        System.out.println("The trapped water : " + trappedRainWaterSum);
    }

    public static void BuySell(int prices[]) {
        int buyingPrice = Integer.MAX_VALUE;
        int maxProfit =0;
        for (int i = 0; i < prices.length; i++) {
            if (buyingPrice<prices[i]) {
                int profit = prices[i] - buyingPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
            else{
                buyingPrice = prices[i];
            }

        }
        System.out.println("Max profit : "+maxProfit);
    }

    public static void main(String[] args) {
        int[] nums = { 1, 5, 7, 8, 9, 3, 4, 89, 1, 3, 2 };
        int[] bin = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int[] bin1 = { 11, 2, -13, 34, 5, -6, 7, 8, -9 };
        int n = 5;
        int index = LinearSearch(nums, n);
        System.out.println("Index : " + index);
        LargestNum(nums);
        int bindex = BinarySearch(bin, n);
        System.out.println("Binary search index : " + bindex);
        ReverseArr(nums);
        System.out.println("Reversed arr: ");
        for (int i = 0; i < nums.length; i++) {

            System.out.print(" " + nums[i]);
        }
        System.out.println();
        System.out.println("Pairs in array ");
        pairs(bin);
        subArray(bin);
        subArraySum(bin);
        maxSubArraySum(bin1);
        prefixMaxSubArraySum(bin1);
        MaxSubarrayySumBykadanes(bin1);
        int height[] = { 4, 2, 0, 6, 3, 2, 5 };
        trappedRainWater(height);
        
        int prices[] = { 7,1,5,3,6,4 };
        BuySell(prices);
    }
}