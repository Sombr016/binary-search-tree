/**
 * BinaryNode - implements a node for a binary tree,
 * inspired by the design in OpenDSA, but defined as
 * a generic class so it can store Strings, ints, etc.
 * @param <E> generic parameter
 */

public class BinaryNode<E> {
    private E value;
    private BinaryNode<E> leftChild;
    private BinaryNode<E> rightChild;

    /**
     * Constructor with a value to store in the node.
     * @param v value to be stored in the node.
     */
    public BinaryNode(E v) {
        value = v;
        leftChild = null;
        rightChild = null;
    }

    /**
     * Constructor with a value to store in the node,
     * and two BinaryNode values to be stored in the
     * left and right subtree.
     * @param v value to be stored in the node.
     * @param l left subtree of this node.
     * @param r right subtree of this node.
     */
    public BinaryNode(E v, BinaryNode<E> l, BinaryNode<E> r) {
        value = v;
        leftChild = l;
        rightChild = r;
    }

    /**
     * Accessor (getter) for the value stored in the node.
     * @return value stored in the node.
     */
    public E getValue() { return value; }
    /**
     * Accessor (setter) that stores (replaces) the value 
     * in the node.
     * @param v value to be stored in the node.
     */
    public void setValue(E v) { value = v; }

    /**
     * Accessor (getter) for the left child of the node.
     * @return left child of the node.
     */
    public BinaryNode<E> getLeft() { return leftChild; }
    /**
     * Accessor (setter) that stores (replaces) the left
     * child of this node.
     * @param l node to be stored as the left subtree of 
     * this node.
     */
    public void setLeft(BinaryNode<E> l) { leftChild = l; }

    /**
     * Accessor (getter) for the right child of the node.
     * @return right child of the node.
     */
    public BinaryNode<E> getRight() { return rightChild; }
    /**
     * Accessor (setter) that stores (replaces) the right
     * child of this node.
     * @param r node to be stored as the right subtree of 
     * this node.
     */
    public void setRight(BinaryNode<E> r) { rightChild = r; }
}

/*
 * Copyright: This programming assignment specification and the 
 * provided sample code are protected by copyright. The professor 
 * is the exclusive owner of copyright of this material. You are 
 * encouraged to take notes and make copies of the specification 
 * and the source code for your own educational use. However, you 
 * may not, nor may you knowingly allow others to reproduce or 
 * distribute the materials publicly without the express written 
 * consent of the professor. This includes providing materials to 
 * commercial course material suppliers such as CourseHero and 
 * other similar services. Students who publicly distribute or 
 * display or help others publicly distribute or display copies or 
 * modified copies of this material may be in violation of 
 * University Policy 406, The Code of Student Responsibility
 * https://legal.uncc.edu/policies/up-406.
 */