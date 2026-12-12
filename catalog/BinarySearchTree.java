
package catalog;

public class BinarySearchTree {

    private BSTNode root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert a book
    public void insert(Book book) {
        root = insertRecursive(root, book);
    }

    private BSTNode insertRecursive(BSTNode current, Book book) {

        if (current == null) {
            return new BSTNode(book);
        }

        if (book.getBookId() < current.data.getBookId()) {
            current.left = insertRecursive(current.left, book);
        }
        else if (book.getBookId() > current.data.getBookId()) {
            current.right = insertRecursive(current.right, book);
        }

        return current;
    }

    // Search for a book by ID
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

    // Display books in ascending ID order
    public Book[] inOrderBooks() {

        int count = countNodes(root);
        Book[] result = new Book[count];

        int[] index = {0};

        inOrderTraversal(root, result, index);

        return result;
    }

    private void inOrderTraversal(BSTNode current, Book[] result, int[] index) {

        if (current != null) {

            inOrderTraversal(current.left, result, index);

            result[index[0]] = current.data;
            index[0]++;

            inOrderTraversal(current.right, result, index);
        }
    }

    private int countNodes(BSTNode current) {

        if (current == null) {
            return 0;
        }

        return 1 + countNodes(current.left) + countNodes(current.right);
    }
}
