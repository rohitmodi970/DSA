public class Question3 {
    public static void q3(int prices[]){
        int maxProfit =0;
        int buyPrice = Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            if (prices[i]>buyPrice) {
                int profit = prices[i] - buyPrice;
                maxProfit=Math.max(maxProfit, profit);

            }else{
                buyPrice =prices[i];
            }
        }
        System.out.println("Max profit: "+maxProfit);
    }
    public static void main(String[] args) {
        int prices[] ={7,6,4,3,1};
        q3(prices); 
    }
}
