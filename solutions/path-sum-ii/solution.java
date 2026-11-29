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
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        list.clear();
        List<Integer> temp = new ArrayList<>() ;
        path(temp,root,targetSum);
        return list;
        
    }
    public void path(List<Integer> l , TreeNode root , int tS){
        if(root == null) return;
        tS-=root.val;
        l.add(root.val);
        if(root.left == null && root.right == null){
            if(tS==0){
                list.add(new ArrayList<>(l));
            }
        }
        path(l,root.left,tS);
        path(l,root.right,tS);
        l.remove(l.size()-1);
        
    }
}