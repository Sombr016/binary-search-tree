/**
 * .
 * BinarySearchTree.java
 * 
 * @version Apr 23, 2024
 * @author Jacob Kilcrease
 * 
 * @param <E> Comparable is a generic type
 */
public class BinarySearchTree<E extends Comparable<E>> extends BST<E> {
    /**
     * Constructor for BinarySearchTree.
     */
    public BinarySearchTree() {
        super();
    }
    // implement all of the abstract methods from BST

    /**
     * add() node to the subtree. This adds node to the
     * tree by maintaining the binary search tree order.
     * 
     * The logic for adding a node is as follows. Compare,
     * using compareTo(), the node being added to the
     * value (E) stored in the treeRoot.
     * 
     * (1) If the result is <= 0, that is if the value being
     * inserted is less than or equal to the value stored
     * in the node at treeRoot then you need to insert it
     * to the left of the treeRoot.
     * 
     * a) If the treeRoot's left child is null, then you must
     * create a new BinaryNode with node as its value and
     * attach it to the left of the treeRoot. Then you are
     * done.
     * 
     * b) However, if there is a left child, then just make a
     * recursive call with the left subtree of treeRoot and
     * the node to be added. Let the recursion do its job.
     * 
     * (2) If the comparison's result was > 0, then the value
     * being inserted is larger than the value at the node
     * stored in treeRoot and thus it belongs on its right
     * subtree. Follow the two bullets above (a, b) but
     * instead processing of processing left, you do it with
     * the right subtree.
     * 
     * @param subtree the root of the subtree
     * @param node    the value to be added
     * @return Binary node that was added to the tree
     */
    @Override
    protected BinaryNode<E> add(BinaryNode<E> subtree, E node) {

        if (subtree == null) {
            return new BinaryNode<E>(node, null, null);
        }

        if (node.compareTo(subtree.getValue()) <= 0) {
            subtree.setLeft(add(subtree.getLeft(), node));
        } else {
            subtree.setRight(add(subtree.getRight(), node));
        }

        return subtree;
    }

    /**
     * Recursive method countNodes() that counts all nodes
     * in the tree.
     * 
     * @param r the root of the (sub)tree to process
     * @return returns the number of nodes.
     */
    @Override
    protected int countNodes(BinaryNode<E> r) {
        if (r == null) {
            return 0;
        }
        return 1 + countNodes(r.getLeft()) + countNodes(r.getRight());
    }

    /**
     * Recursive method computeHeight() returning the
     * height of the tree. The height of the tree is the
     * number of edges in the path from the root to the
     * furthest terminal node.
     * 
     * For empty trees (i.e., root == null), height is 0,
     * and for a tree with just a root node
     * (i.e., root.getLeft() == null, root.getRight() == null)
     * the height is still 0, as there is no path.
     * 
     * Think of the height of a tree as the largest height
     * of the two subtrees (left and right).
     * 
     * @param r the root of the (sub)tree to process
     * @return returns the height of the tree.
     */
    @Override
    protected int computeHeight(BinaryNode<E> r) {

        if (r == null || r.getLeft() == null && r.getRight() == null) {
            return 0;
        }

        int leftHeight = computeHeight(r.getLeft());
        int rightHeight = computeHeight(r.getRight());

        return Math.max(leftHeight, rightHeight) + 1;

    }

    /**
     * Recursive method countLeaves() returning the number
     * of leaves in the tree. Remember, a leaf node,
     * sometimes called a terminal node, is a node with
     * no children, that is node.getLeft() == null and
     * node.getRight() == null.
     * 
     * @param r the root of the (sub)tree to process
     * @return returns the count of leaves.
     */
    @Override
    protected int countLeaves(BinaryNode<E> r) {

        if (r == null) {
            return 0;
        }

        if (r.getLeft() == null && r.getRight() == null) {
            return 1;
        }

        return countLeaves(r.getLeft()) + countLeaves(r.getRight());
    }

    /**
     * Recursive method countInternalNodes() returning
     * the number of internal nodes in the tree. Remember,
     * an internal node is a node with one child or two
     * children.
     * 
     * @param r the root of the (sub)tree to process.
     * @return returns the count of internal nodes.
     */
    @Override
    protected int countInternalNodes(BinaryNode<E> r) {

        if (r == null) {
            return 0;
        }

        if (r.getLeft() != null || r.getRight() != null) {
            return 1 + countInternalNodes(r.getLeft()) + countInternalNodes(r.getRight());
        }

        else{
            return 0;
        }
            
    }

}