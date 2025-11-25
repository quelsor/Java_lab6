package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RedBlackTreeTest {
    private RedBlackTree<Integer> rbTree;

    @BeforeEach
    void setUp() {
        rbTree = new RedBlackTree<>();
    }

    @Test
    void testInsertAndInOrderTraversal() {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(5);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("5 10 15 20 25 ", inOrderOutput.toString());
    }

    @Test
    void testRootIsBlack() {
        rbTree.insert(10);
        assertEquals(Color.BLACK, rbTree.root.color, "Root should be black after insertion.");
    }

    @Test
    void testInsertionsMaintainRBProperties() {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(30);
        rbTree.insert(5);
        rbTree.insert(1);

        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties.");
    }

    @Test
    void testInsertFixesViolations() {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(30);

        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after fixing violations.");
    }

    @Test
    void testDisplayTree() {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(5);

        rbTree.displayTree();
    }

    @Test
    void testDeleteLeafNode() throws Exception {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);

        rbTree.delete(25);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("15 20 ", inOrderOutput.toString(), "In-order traversal after deleting a leaf node should be '15 20 '");
        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after deleting a leaf node.");
    }

    @Test
    void testDeleteNodeWithOneChild() throws Exception {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);

        rbTree.delete(15);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("10 20 25 ", inOrderOutput.toString(), "In-order traversal after deleting a node with one child should be '10 20 25 '");
        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after deleting a node with one child.");
    }

    @Test
    void testDeleteNodeWithTwoChildren() throws Exception {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(17);

        rbTree.delete(15);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("10 17 20 25 ", inOrderOutput.toString(), "In-order traversal after deleting a node with two children should be '10 17 20 25 '");
        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after deleting a node with two children.");
    }

    @Test
    void testDeleteRoot() throws Exception {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);

        rbTree.delete(20);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("15 25 ", inOrderOutput.toString(), "In-order traversal after deleting the root should be '15 25 '");
        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after deleting the root.");
    }

    @Test
    void testMultipleDeletesMaintainRBProperties() throws Exception {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(5);
        rbTree.insert(30);

        rbTree.delete(10);
        rbTree.delete(25);
        rbTree.delete(5);

        StringBuilder inOrderOutput = new StringBuilder();
        inOrder(rbTree, rbTree.root, inOrderOutput);
        assertEquals("15 20 30 ", inOrderOutput.toString(), "In-order traversal after multiple deletions should be '15 20 30 '");
        assertTrue(checkRBProperties(rbTree.root), "Tree does not maintain Red-Black properties after multiple deletions.");
    }

    @Test
    void deleteNonExistingElement() {
        rbTree.insert(20);
        rbTree.insert(15);
        rbTree.insert(25);
        rbTree.insert(10);
        rbTree.insert(5);
        rbTree.insert(30);

        assertThrows(Exception.class, () -> rbTree.delete(99));
    }

    private void inOrder(RedBlackTree<Integer> tree, Node<Integer> node, StringBuilder output) {
        if (node != tree.TNULL) {
            inOrder(tree, node.left, output);
            output.append(node.data).append(" ");
            inOrder(tree, node.right, output);
        }
    }

    private boolean checkRBProperties(Node<Integer> node) {
        if (node == rbTree.root && node.color != Color.BLACK) {
            return false;
        }

        if (node.color == Color.RED) {
            if (node.left.color == Color.RED || node.right.color == Color.RED) {
                return false;
            }
        }

        if (node != rbTree.TNULL) {
            return checkRBProperties(node.left) && checkRBProperties(node.right);
        }

        return true;
    }
}