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
    int ans = 0 ;
    public int pathSum(TreeNode root, int targetSum) {

        dfs(root,targetSum);
        return ans;
    }
    public void dfs(TreeNode root, long tS){
        if(root == null)return;
        cnt(root,tS);
        dfs(root.left,tS);
        dfs(root.right,tS);

    }
    public void cnt(TreeNode root, long tS){
        if(root == null) return;
        tS-=root.val;
        if(tS == 0) ans++;
        cnt(root.left,tS);
        cnt(root.right,tS);
    }
    //     cnt = 0 ;
    //     dfs(root,targetSum);
    //     return cnt;
    // }
    // public void dfs(TreeNode root, int tS){

    //     if(root == null) return;
    //     cnt(root,tS,0);
    //     dfs(root.left,tS);
    //     dfs(root.right,tS);

    // }
    // public void cnt(TreeNode root , int tS, long currSum){
    //     if(root == null) return;
    //     long sum = currSum+root.val;
    //     if(sum == tS) cnt++;
    //     cnt(root.left,tS,sum);
    //     cnt(root.right,tS,sum);


    // }
}