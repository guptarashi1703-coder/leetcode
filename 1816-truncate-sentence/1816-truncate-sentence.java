class Solution {
    public String truncateSentence(String s, int k) {
        String[] ar=s.split(" ");
        String ans="";
        for(int i=0;i<k;i++){
            ans+=ar[i]+" ";
        }return ans.trim();
    }
}