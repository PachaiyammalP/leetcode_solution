/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    public String serialize(TreeNode root) {
        if (root == null) {
            return "#";
        }

        return root.val + "," +
               serialize(root.left) + "," +
               serialize(root.right);
    }

    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        int[] index = {0};

        return build(arr, index);
    }

    private TreeNode build(String[] arr, int[] index) {
        if (arr[index[0]].equals("#")) {
            index[0]++;
            return null;
        }

        TreeNode node = new TreeNode(
            Integer.parseInt(arr[index[0]++])
        );

        node.left = build(arr, index);
        node.right = build(arr, index);

        return node;
    }
}


// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));