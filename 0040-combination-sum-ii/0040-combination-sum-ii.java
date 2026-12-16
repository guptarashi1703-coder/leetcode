class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        fun(candidates,target,0,new ArrayList<>(),ans);
        return ans;
    }public void fun(int[] candidates,int target,int s,List<Integer> curr,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=s;i<candidates.length;i++){
            if(candidates[i]>target){
                break;
            }if(i>s && candidates[i]==candidates[i-1]){
                continue;
            }
            curr.add(candidates[i]);
            fun(candidates,target-candidates[i],i+1,curr,ans);
            curr.remove(curr.size()-1);
        }
    }
}