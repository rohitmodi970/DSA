public class BuyandSellStocks {
    public static void buyAndSellstocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i=0;i<prices.length;i++){
            if (buyPrice<prices[i]) {//prices[i] = todays  selling price
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
                
            }
            else{
                buyPrice = prices[i];//sellingPrice>buyPrice
            }
        }
        System.out.println("Max profit: "+maxProfit);
    }
    public static void main(String[] args) {
        int prices[] = {7,1,5,3,6,4};
        buyAndSellstocks(prices);
    } 
}
