class Solution {
    public boolean checkIfPangram(String sentence) {
        int[] fr=new int[26];
        for(int i=0;i<sentence.length();i++){
            fr[sentence.charAt(i)-'a']++;
        }for(int i=0;i<26;i++){
            if(fr[i]==0){
                return false;
            }
        }return true;
    }
}