
package catalog;

public class BookLinkedList {

    private BookNode head;
    private int size;

    public BookLinkedList() {
        head = null;
        size = 0;
    }

    // Add book at the end
    public void add(Book book) {

        BookNode newNode = new BookNode(book);

        if (head == null) {
            head = newNode;
        } else {

            BookNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    // Search book by ID
    public Book sequentialSearch(int bookId) {

        BookNode current = head;

        while (current != null) {

            if (current.data.getBookId() == bookId) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // Convert linked list to array
    public Book[] toArray() {

        Book[] result = new Book[size];

        BookNode current = head;
        int index = 0;

        while (current != null) {

            result[index] = current.data;

            current = current.next;
            index++;
        }

        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
