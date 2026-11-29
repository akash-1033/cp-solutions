class Solution {
    public final TreeNode getTargetCopy(final TreeNode o, final TreeNode c, final TreeNode t) {
        if (o == null) {
            return null;
        }
        if (o == t) {
            return c;
        }
        TreeNode a = getTargetCopy(o.left, c.left, t);
        TreeNode b = getTargetCopy(o.right, c.right, t);
        return a != null ? a : (b != null ? b : null);
    }
}
