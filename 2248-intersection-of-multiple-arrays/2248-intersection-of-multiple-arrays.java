class Solution {
    public List<Integer> intersection(int[][] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        int[] fr=new int[1001];
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums[i].length;j++){
                fr[nums[i][j]]++;
            }
        }for(int i=0;i<fr.length;i++){
            if(fr[i]==nums.length){
                list.add(i);
            }
        }return list;
    }
}