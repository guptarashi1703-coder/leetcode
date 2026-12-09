class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
    int s=0;
    for(int i=0;i<arr.length;i++){
        s+=arr[i];
    }if(s%3!=0){
        return false;
    }int t=s/3;
    int l=0;
    int r=arr.length-1;
    int sl=arr[l++];
    int sr=arr[r--];
    while(l<=r){
        if(sl!=t){
            sl+=arr[l++];
        }else if(sr!=t){
            sr+=arr[r--];
        }else if(sl==t && sr==t){
        return true;
        }
    }return false;
   }
}