
package catalog;

public class BinarySearchTree {

    private BSTNode root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert book
    public boolean insert(Book book) {

        if (root == null) {
            root = new BSTNode(book);
            return true;
        }

        return insertRecursive(root, book);
    }

    private boolean insertRecursive(BSTNode current, Book book) {

        if (book.getBookId() < current.data.getBookId()) {

            if (current.left == null) {
                current.left = new BSTNode(book);
                return true;
            }

            return insertRecursive(current.left, book);

        } else if (book.getBookId() > current.data.getBookId()) {

            if (current.right == null) {
                current.right = new BSTNode(book);
                return true;
            }

            return insertRecursive(current.right, book);
        }

        return false;
    }

    // Search book
    public Book search(int bookId) {

        return searchRecursive(root, bookId);
    }

    private Book searchRecursive(BSTNode current, int bookId) {

        if (current == null) {
            return null;
        }

        if (bookId == current.data.getBookId()) {
            return current.data;
        }

        if (bookId < current.data.getBookId()) {
            return searchRecursive(current.left, bookId);
        }

        return searchRecursive(current.right, bookId);
    }

    // Count BST nodes
    private int countNodes(BSTNode current) {

        if (current == null) {
            return 0;
        }

        return 1 + countNodes(current.left)
                 + countNodes(current.right);
    }

    // Return books in ascending ID order
    public Book[] inOrderBooks() {

        Book[] result = new Book[countNodes(root)];

        int[] index = {0};

        inOrderRecursive(root, result, index);

        return result;
    }

    private void inOrderRecursive(
            BSTNode current, Book[] result, int[] index) {

        if (current != null) {

            inOrderRecursive(current.left, result, index);

            result[index[0]] = current.data;
            index[0]++;

            inOrderRecursive(current.right, result, index);
        }
    }
}
