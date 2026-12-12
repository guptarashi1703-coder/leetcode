class Solution {
    public int buyChoco(int[] prices, int money) {
      int m1=Integer.MAX_VALUE;
      int m2=Integer.MAX_VALUE;
      for(int i=0;i<prices.length;i++){
        if(prices[i]<m1){
            m2=m1;
            m1=prices[i];
        }else if(prices[i]<m2){
            m2=prices[i];
        }
      }int s=m1+m2;
      if(s<=money){
        return money-s;
      }return money;
    }
}