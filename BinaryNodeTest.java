import static org.junit.Assert.*;
import org.junit.*;

/**
 * BinaryNodeTest to test the BinaryNode.
 */
public class BinaryNodeTest
{
    /**
     * Test constructor with 1 argument.
     */
    @Test
    public void testBuildNode1()
    {
        BinaryNode<String> node = new BinaryNode<>("A");
        assertNotNull("Node can't be null", node);
        assertEquals("Get value failed", "A", node.getValue());
        assertNull("Left child found when non was expected", node.getLeft());
        assertNull("Right child found when none was expected", node.getRight());
    }

    /**
     * Test constructor with 3 arguments.
     */
    @Test
    public void testBuildNode2()
    {
        BinaryNode<String> node = new BinaryNode<>("A",
            new BinaryNode<>("L"), new BinaryNode<>("R"));
        assertNotNull("Node can't be null", node);
        assertEquals("Get value failed", "A", 
            node.getValue());
        assertEquals("Left child is wrong", "L", 
            node.getLeft().getValue());
        assertEquals("Right child is wrong", "R", 
            node.getRight().getValue());
        assertNull("No left granchild", 
            node.getLeft().getLeft());
        assertNull("No left granchild", 
            node.getLeft().getRight());
        assertNull("No right granchild", 
            node.getRight().getLeft());
        assertNull("No right granchild", 
            node.getRight().getRight());
    }

    /**
     * Test setValue.
     */
    @Test
    public void testSetValue()
    {
        BinaryNode<String> node = new BinaryNode<>("A");
        assertNotNull("Node can't be null", node);
        assertEquals("Get value failed", "A", node.getValue());
        assertNull("Left child found when non was expected",
            node.getLeft());
        assertNull("Right child found when none was expected", 
            node.getRight());
        node.setValue("B");
        assertEquals("Get value failed", "B", node.getValue());
        assertNull("Left child found when non was expected", 
            node.getLeft());
        assertNull("Right child found when none was expected", 
            node.getRight());
    }

    /**
     * Test setLeft.
     */
    @Test
    public void testSetLeft()
    {
        BinaryNode<String> node = new BinaryNode<>("A");
        assertNotNull("Node can't be null", node);
        assertEquals("Get value failed", "A", node.getValue());
        assertNull("Left child found when non was expected", 
            node.getLeft());
        assertNull("Right child found when none was expected", 
            node.getRight());

        BinaryNode<String> left = new BinaryNode<>("L");
        assertNotNull("Node can't be null", left);
        assertEquals("Get value failed", "L", left.getValue());
        assertNull("Left child found when non was expected", 
            left.getLeft());
        assertNull("Right child found when none was expected", 
            left.getRight());

        node.setLeft(left);

        assertEquals("Left child missing", left, 
            node.getLeft());
        assertEquals("Left child is wrong", "L", 
            node.getLeft().getValue());
        assertNull("Right child found when none was expected", 
            node.getRight());
        assertEquals("Get value failed", "L", 
            node.getLeft().getValue());
        assertNull("Left child found when non was expected", 
            left.getLeft());
        assertNull("Right child found when none was expected", 
            left.getRight());
    }

    /**
     * Test setRight.
     */
    @Test
    public void testSetRight()
    {
        BinaryNode<String> node = new BinaryNode<>("A");
        assertNotNull("Node can't be null", node);
        assertEquals("Get value failed", "A", 
            node.getValue());
        assertNull("Left child found when non was expected", 
            node.getLeft());
        assertNull("Right child found when none was expected", 
            node.getRight());

        BinaryNode<String> right = new BinaryNode<>("R");
        assertNotNull("Node can't be null", right);
        assertEquals("Get value failed", "R", right.getValue());
        assertNull("Left child found when non was expected", 
            node.getLeft());
        assertNull("Right child found when none was expected", 
            right.getRight());

        node.setRight(right);

        assertEquals("Right child missing", right, node.getRight());
        assertEquals("Right child is wrong", "R", node.getRight().getValue());
        assertNull("Left child found when none was expected", node.getLeft());
        assertEquals("Get value failed", "R", node.getRight().getValue());
        assertNull("Left child found when non was expected", right.getLeft());
        assertNull("Right child found when none was expected", right.getRight());
    }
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
