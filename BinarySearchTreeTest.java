import org.junit.*;
import static org.junit.Assert.*;

/**.
 * Test for BinarySearchTree.
 */
public class BinarySearchTreeTest {

    private BinarySearchTree<String> tree;
    private BinarySearchTree<String> empty;

    /**.
     * Sets up variables for testing.
     */
    @Before
    public void setUp() {
        tree = new BinarySearchTree<String>();
        empty = new BinarySearchTree<String>();

        tree.add("G");
        tree.add("B");
        tree.add("I");
        tree.add("A");
        tree.add("C");
    }

    /**.
     * tests countNodes.
     */
    @Test
    public void testCountNodes() {
        assertEquals(0,empty.countNodes());
        assertEquals(5, tree.countNodes());
    }

    /**.
     * tests add.
     */
    @Test
    public void testAdd() {
        tree.add("Z");
        tree.add(null);
        assertEquals(6, tree.countNodes());
    }

    /**.
     * tests computeHeight.
     */
    @Test
    public void testComputeHeight() {
        assertEquals(0,empty.computeHeight());
        assertEquals(2, tree.computeHeight());
    }

    /**.
     * tests countLeaves.
     */
    @Test
    public void testCountLeaves() {
        assertEquals(0,empty.countLeaves());
        assertEquals(3, tree.countLeaves());
    }

    /**.
     * tests countInternalNodes.
     */
    @Test
    public void testCountInternalNodes() {
        assertEquals(0,empty.countInternalNodes());
        assertEquals(2, tree.countInternalNodes());
    }
}
