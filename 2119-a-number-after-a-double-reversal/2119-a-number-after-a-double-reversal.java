class Solution {
    public boolean isSameAfterReversals(int num) {
        if(num==0){
            return true;
        }int rev1=0;
        int temp=num;
       while(num>0){
        rev1=rev1*10+(num%10);
        num/=10;
       }int rev2=0;
       while(rev1>0){
        rev2=rev2*10+(rev1%10);
        rev1/=10;
       }return temp==rev2;
    }
}