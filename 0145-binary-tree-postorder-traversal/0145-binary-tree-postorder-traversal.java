/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        ArrayList<Integer> ar=new ArrayList<>();
        trav(root,ar);
        return ar;
    }public static void trav(TreeNode root,ArrayList<Integer> ar){
        if(root==null){
            return;
        }trav(root.left,ar);
        trav(root.right,ar);
        ar.add(root.val);
    }
}