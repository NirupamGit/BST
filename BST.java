import java.util.ArrayList;

public class BST {
    Node root;
    Node rightNode;
    Node leftNode;

    public BST() {
        root = null;

    }

    public void insert(int key) {
        if(root == null){
            root = new Node(key);
        }
        insert(key, root);
    }

    private Node insert(int key, Node node) {
        if (key < node.key && node.left == null) {
            node.left = new Node(key);
        } 
        if(key < node.key && node.left!=null){
            insert (key, node.left);
        }
        if (key > node.key && node.right==null) {
            node.right = new Node(key);
        }
        if(key > node.key && node.right != null){
            insert (key, node.right);
        }
        return node;
    }

    public boolean search(Node node, int key) {
        if (node == null) {
            return false;
        }
        if (key == node.key) {
            return true;
        }
        if (key < node.key) {
            return search(node.left, key);
        } else {
            return search(node.right, key);
        }

    }

    public void remove(int key) {
        if(root == null){
            System.out.println("nothing to remove");
            return;
        }
        remove(root,key);
    }
    public Node remove(Node node, int key) {
        // empty
        if (root == null) {
            return null;
        }
        // is it the root
        if (node.key > key) {
            node.left = remove(node.left, key);
        } else if (root.key < key) {
            node.right = remove(node.right, key);
        } else {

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
        for (int i=0; i<result.size(); i++) {
            resultStr+=result.get(i);
        }
      
      return resultStr;
    }

    private void toString(Node node, int level, ArrayList<ArrayList<Integer>> output) {
        if(node==null) {
            return;
        }
        if (level >= output.size()) {
            output.add(new ArrayList<>());
        }
        if(node.left==null) {
            toString(node.right,level+1, output);
        }
        output.get(level).add(node.key);
        toString(node.left, level + 1, output);
        toString(node.right, level + 1, output);

    }

    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and
        // recursively check for left sub tree and right sub tree
        if (root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key)
                && isBSTOrNot(root.right, root.key, maxValue)) {
            return true;
        }
        return false;
    }

    // rotates the tree such that the subRoot is replaced with it's right child with
    // subRoot becoming the left child of the new subRoot. prev now points to the
    // new subRoot.

    public void rotateLeft(Node subRoot, Node prev) {
        Node newRoot = subRoot.right;
        subRoot.right = newRoot.left;
        newRoot.left = subRoot;
        if(prev == null) {
            newRoot=root;
        }
        if (prev.left == subRoot) {
            prev.left = newRoot;
        } 
        else {
            prev.right = newRoot;
        }
    }

    // rotates the tree such that the subRoot is replaced with it's left child with
    // subRoot becoming the right child of the new subRoot. prev now points to the
    // new subRoot.

    public void rotateRight(Node subRoot, Node prev) {
        Node newRoot = subRoot.left;
        subRoot.left = newRoot.right;
        newRoot.right = subRoot;
        if(prev == null) {
            newRoot=root;
        }
        if (prev.left == subRoot) {
            prev.left = newRoot;
        }
        else {
            prev.right = newRoot;
        }
    }

    // returns the height of the node 

    /*Please note*** We defined height as "the number of vertices below the input node in the longest path to a leaf" 
    which is the more mathematical definition. However for figuring out the balance of our tree it will be a lot easier to define height as 
    "the number of nodes (including the input node) in the longest path from the node to a leaf". I recommend coding this using the latter definition. */
    public int height(Node node){
        int countL = 0;
        int countR = 0;
        int highestCount = 0;
        if(node.left!=null) {
            countL+=height(node.left);
        }
        if(node.right!=null)  {
            countR+=height(node.right)+1;
        }
        if(countL<countR) {
            highestCount=countR;
        }
        else if(countR<countL) {
            highestCount=countL;
        }
        return highestCount;

        
    }

    //returns the balance at the specified node
    public int balance(Node node){
        return height(node.right)-height(node.left);
    }

   public void printTree(){
        printTree(root, null, false);
    }
    // public void updateNode (Node node, Node prev) {

    // }
    public Node insertAVL(Node node, int key) {
        if(root==null) {
            return new Node(key);
        }
        if (key < node.key){
            node.left = insert(key,node.left);
        }
        else if (key > node.key) {
            node.right = insert(key, node.right);
        }
        else {
            return node;
        }
        int balanceFactor = balance(node);
        // Left-Left case
        if (balanceFactor > 1 && key < node.left.key) {
            rotateLeft(node,node.left);
        }
        // Right-Right case
        if (balanceFactor < -1 && key > node.right.key) {
            rotateRight(node, node.right);
        }
        //Left-Right case
        if(balanceFactor < 1 && key < node.left.right.key) {
            rotateLeft(node, node.left);
            rotateRight(node, node.right);
        }
        return node;
    }

    public void printTree(Node root, Trunk prev, boolean isLeft) {
        if (root == null) {
            return;
        }

        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);

        printTree(root.right, trunk, true);

        if (prev == null) {
            trunk.str = "———";
        } else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        } else {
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

    // please use the following pieces of code to display your tree in a more easy
    // to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p) {
        if (p == null) {
            return;
        }

        showTrunks(p.prev);
        System.out.print(p.str);
    }

    public static void main(String[] args) {
        BST bst=new BST();
        bst.insert(4);
        bst.insert(5);
        bst.insert(6);
        bst.insert(7);
        bst.rotateLeft(bst.leftNode, bst.root);
        bst.printTree();
    }

}