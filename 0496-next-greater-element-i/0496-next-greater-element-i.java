class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[10001];
        Arrays.fill(ans,-1);
        for(int i=0;i<nums2.length;i++){
                while(!st.isEmpty() && nums2[i]>st.peek()){
                    ans[st.pop()]=nums2[i];
                }  
        st.push(nums2[i]);
        }int[] res=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            res[i]=ans[nums1[i]];
        }
        return res;
    }
}