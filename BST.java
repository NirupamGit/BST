import java.util.ArrayList;

public class BST {
Node root;
Node rightNode;
Node leftNode;

    public BST()
    {
         root = null;
         rightNode=root.right;
         rightNode=root.left;
         
    }

    public void insert(int key) {
        root = insert(key, root);
    }

    private Node insert(int key, Node node) {
        if(node==null) {
            return new Node(key);
        }
        if(key<node.key) {
            node.left=insert(key,node.left);
        }
        else if(key>node.key) {
            node.right=insert(key, node.right);
        }
        return node;
    }

    public boolean search(Node node, int key){
        if (node == null) {
            return false;
        }
        if (key == node.key) {
            return true;
        }
        if (key < node.key) {
            return search(node.left, key);
        }
        else {
            return search(node.right, key);
        }

    }

    public Node remove(Node node, int key){
        //empty
        if(root==null) {
            return null;
        }
        //is it the root
        if (node.key > key) {
            node.left = remove(node.left, key);
        } 
        else if (root.key < key) {
            node.right = remove(node.right, key);
        }
        else {
            
            if (root.left == null) { 
                return node.right;
            }
            if (root.right == null) {
                return node.left;
            }
            Node next = findMin(node.right);
            node.key = next.key;
            node.right = remove(node.right, next.key);
        }
        return root;

    }
    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public String toString(){
        ArrayList<ArrayList<Integer>>result = new ArrayList();
        toString(root, 0, result);
        String resultStr="";
        for (int i=0; i<result.size(), i++) {
            resultStr
        }
      
      return resultStr;
    }
    private void toString(Node node, int level, ArrayList<ArrayList<Integer>> output) {
        if(level>=output.size()) {
            output.add(new ArrayList<>());
        }
        output.get(level).add(node.key);      
        toString(node.left, level+1, output);  
        toString(node.right, level+1, output);
        
       
    }

    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and recursively check for left sub tree and right sub tree
        if(root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key) && isBSTOrNot(root.right, root.key, maxValue)){
            return true;
        }
        return false;
    }

    // rotates the tree such that the subRoot is replaced with it's right child with subRoot becoming the left child of the new subRoot. prev now points to the new subRoot.

    public void rotateLeft(Node subRoot, Node prev) {
    Node newRoot = subRoot.right;
    subRoot.right = newRoot.left;
    newRoot.left = subRoot;
    if (prev == null) {
        root = newRoot;
    }
    else if (prev.left == subRoot) {
        prev.left = newRoot;
    }
    else {
        prev.right = newRoot;
    }
}
    
    // rotates the tree such that the subRoot is replaced with it's left child with subRoot becoming the right child of the new subRoot. prev now points to the new subRoot.

    public void rotateRight(Node subRoot, Node prev) {
    Node newRoot = subRoot.left;
    subRoot.left = newRoot.right;
    newRoot.right = subRoot;
    if (prev == null) {
        root = newRoot;
    }
    else if (prev.left == subRoot) {
    prev.left = newRoot;
    }
    else {
        prev.right = newRoot;
    }
    }
    
    private void printTree(Node root, Trunk prev, boolean isLeft)
    {
        if (root == null) {
            return;
        }
 
        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);
 
        printTree(root.right, trunk, true);
 
        if (prev == null) {
            trunk.str = "———";
        }
        else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        }
        else {
            trunk.str = "`———";
            prev.str = prev_str;
        }
 
        showTrunks(trunk);
        System.out.println(" " + root.key);
 
        if (prev != null) {
            prev.str = prev_str;
        }
        trunk.str = "   |";
 
        printTree(root.left, trunk, false);
    }
     // please use the following pieces of code to display your tree in a more easy to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p)
    {
        if (p == null) {
            return;
        }
 
        showTrunks(p.prev);
        System.out.print(p.str);
    }
    public static void main(String[] args) {

    }

}