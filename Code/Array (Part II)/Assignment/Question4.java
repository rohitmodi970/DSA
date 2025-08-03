public class Question4 {
    public static void q4(int nums[]){
        int n = nums.length;
        //cal left max
        int maxLeft[] = new int[n];
        maxLeft[0]=nums[0];
        for(int i=1;i<n;i++){
            maxLeft[i] = Math.max(maxLeft[i-1], nums[i]);
        }
        //cal left max
        int maxRight[] = new int[n];
        maxRight[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            maxRight[i] = Math.max(maxRight[i+1], nums[i]);
        }
        int trappWater =0;
        for(int i=0;i<n;i++){
            int waterLevel = Math.min(maxLeft[i], maxRight[i]);
            trappWater +=waterLevel-nums[i];
        }
        System.out.println("The total trapped water area: "+trappWater);
    }
    public static void main(String[] args) {
        int height[]={4,2,0,3,2,5};
        q4(height);
    }
}
