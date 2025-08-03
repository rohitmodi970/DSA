public class TrappingRainWater {
    public static void trapping_rain_water(int height[]){
        int n = height.length;
        //calculate left max boundary -aaray
        int leftMax[] = new int [n];
        leftMax[0] = height[0];
        for(int i=1;i<n;i++){
            leftMax[i] = Math.max(leftMax[i-1], height[i]);
        }
        //calculate right max boundary -array
        int rightMax[] = new int [n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }
        int trappedWater = 0;
        //loop
        for(int i=0;i<n;i++){
            //waterLevel = min(leftmax bound,rightmax bound)
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            //trapped water = waterLevel -height[i]
            trappedWater +=waterLevel-height[i];

        }
        System.out.println("The trapped water :"+trappedWater);
    }
    public static void main(String[] args) {
        // int height[]={4,2,0,6,3,2,5};
        int height[]={4,2,0,3,2,5};
        trapping_rain_water(height);
    }
}
