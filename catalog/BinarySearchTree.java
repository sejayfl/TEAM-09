
package catalog;

public class BinarySearchTree {

    private BSTNode root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert a book into the BST
    public boolean insert(Book book) {
        if (search(book.getBookId()) != null) {
            return false; // Duplicate accession number
        }

        root = insertRecursive(root, book);
        return true;
    }

    private BSTNode insertRecursive(BSTNode current, Book book) {

        if (current == null) {
            return new BSTNode(book);
        }

        if (book.getBookId() < current.book.getBookId()) {
            current.left = insertRecursive(current.left, book);
        } else if (book.getBookId() > current.book.getBookId()) {
            current.right = insertRecursive(current.right, book);
        }

        return current;
    }

    // Search for a book by accession number
    public Book search(int bookId) {
        BSTNode current = root;

        while (current != null) {

            if (bookId == current.book.getBookId()) {
                return current.book;
            } else if (bookId < current.book.getBookId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // Display books in ascending accession-number order
    public void displayInOrder() {
        if (root == null) {
            System.out.println("The catalog is empty.");
            return;
        }

        inOrderRecursive(root);
    }

    private void inOrderRecursive(BSTNode current) {

        if (current != null) {
            inOrderRecursive(current.left);
            current.book.displayInfo();
            inOrderRecursive(current.right);
        }
    }
}
