/**
 * BST - abstract class for class project. It defines
 * the public facing methods for a BinarySearchTree
 * and declares as abstract methods for the student to
 * complete.
 * @param <E> generic parameter
 */

public abstract class BST<E extends Comparable<E>>
{
    /**
     * Root for the tree.
     */
    private BinaryNode<E> root;

    /**
     * Default constructor, just sets the root to null.
     */
    public BST()
    {
        root = null;
    }

    /**
     * Accessor for the root of the tree.
     * @return returns the root of the tree
     */
    public BinaryNode<E> getRoot()
    {
        return root;
    }

    /**
     * Public facing add method. This handles the few special
     * cases and delegates to add(root, node) to do the
     * work of attaching the node.
     * @param node the value to be added to the tree
     */
    public void add(E node)
    {
        if (node == null) {
            return; // do nothing
        }
        else if (root == null) {
            // first time, just set the root
            root = new BinaryNode<E>(node);
        }
        else {    // no special case, attach it
            add(root, node);
        }
    }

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
     * @param node the value to be added
     */
    protected abstract BinaryNode<E> add(BinaryNode<E> subtree, E node);


    /**
     * Count the number of notes in the tree by delegating
     * to the countNodes(r) method.
     * @return number of nodes in the tree
     */
    public int countNodes()
    {
        return countNodes(root);
    }

    /**
     * Recursive method countNodes() that counts all nodes
     * in the tree.
     * 
     * @param r the root of the (sub)tree to process
     * @return returns the number of nodes.
     */
    protected abstract int countNodes(BinaryNode<E> r);


    /**
     * Compute the height of the by delegating
     * to the computeHeight(root) method.
     * @return height of the tree
     */
    public int computeHeight()
    {
        return computeHeight(root);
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
    protected abstract int computeHeight(BinaryNode<E> r);


    /**
     * Count the leaf nodes in the tree. A leaf node 
     * is a node with no children. Delegates the work
     * to the countLeaves(root) method.
     * 
     * @return returns the count of leaves.
     */
    public int countLeaves()
    {
        return countLeaves(root);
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
    protected abstract int countLeaves(BinaryNode<E> r);

    /**
     * Count the internal nodes in the tree. An internal
     * node is a node one or two children. Delegates the work
     * to the countInternalNodes(root) method.
     * 
     * @return returns the count of internal nodes.
     */
    public int countInternalNodes()
    {
        return countInternalNodes(root);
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
    protected abstract int countInternalNodes(BinaryNode<E> r);
}
