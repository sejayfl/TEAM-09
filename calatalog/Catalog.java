
package catalog;

import java.util.ArrayList;
import java.util.Comparator;

public class Catalog {

    private ArrayList<Book> books;
    private BinarySearchTree bst;

    public Catalog() {
        books = new ArrayList<>();
        bst = new BinarySearchTree();
    }

    // =====================================
    // ADD BOOK
    // =====================================

    public boolean addBook(Book book) {

        if (bst.search(book.getBookId()) != null) {
            System.out.println("A book with this accession number already exists.");
            return false;
        }

        books.add(book);
        bst.insert(book);

        System.out.println("Book successfully added!");
        return true;
    }

    // =====================================
    // DISPLAY BOOKS
    // =====================================

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n===== BOOK CATALOG =====");

        for (Book book : books) {
            book.displayInfo();
        }
    }

    // =====================================
    // BST SEARCH
    // =====================================

    public Book searchBST(int bookId) {
        return bst.search(bookId);
    }

    // =====================================
    // SEQUENTIAL SEARCH
    // =====================================

    public Book sequentialSearch(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // =====================================
    // ITERATIVE BINARY SEARCH
    // =====================================

    public Book iterativeBinarySearch(int bookId) {

        ArrayList<Book> sortedBooks = getSortedBooks();

        int low = 0;
        int high = sortedBooks.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            int currentId = sortedBooks.get(mid).getBookId();

            if (currentId == bookId) {
                return sortedBooks.get(mid);
            } else if (bookId < currentId) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return null;
    }

    // =====================================
    // RECURSIVE BINARY SEARCH
    // =====================================

    public Book recursiveBinarySearch(int bookId) {

        ArrayList<Book> sortedBooks = getSortedBooks();

        return recursiveBinarySearchHelper(
            sortedBooks, bookId, 0, sortedBooks.size() - 1
        );
    }

    private Book recursiveBinarySearchHelper(
            ArrayList<Book> list, int bookId, int low, int high) {

        if (low > high) {
            return null;
        }

        int mid = low + (high - low) / 2;
        int currentId = list.get(mid).getBookId();

        if (currentId == bookId) {
            return list.get(mid);
        } else if (bookId < currentId) {
            return recursiveBinarySearchHelper(
                list, bookId, low, mid - 1
            );
        } else {
            return recursiveBinarySearchHelper(
                list, bookId, mid + 1, high
            );
        }
    }

    // =====================================
    // GET SORTED COPY
    // =====================================

    private ArrayList<Book> getSortedBooks() {

        ArrayList<Book> sorted = new ArrayList<>(books);

        sorted.sort(Comparator.comparingInt(Book::getBookId));

        return sorted;
    }

    // =====================================
    // BUBBLE SORT
    // =====================================

    public ArrayList<Book> bubbleSort() {

        ArrayList<Book> list = new ArrayList<>(books);

        for (int i = 0; i < list.size() - 1; i++) {

            for (int j = 0; j < list.size() - i - 1; j++) {

                if (list.get(j).getBookId()
                        > list.get(j + 1).getBookId()) {

                    Book temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        return list;
    }

    // =====================================
    // SELECTION SORT
    // =====================================

    public ArrayList<Book> selectionSort() {

        ArrayList<Book> list = new ArrayList<>(books);

        for (int i = 0; i < list.size() - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < list.size(); j++) {

                if (list.get(j).getBookId()
                        < list.get(minIndex).getBookId()) {

                    minIndex = j;
                }
            }

            Book temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }

        return list;
    }

    // =====================================
    // INSERTION SORT
    // =====================================

    public ArrayList<Book> insertionSort() {

        ArrayList<Book> list = new ArrayList<>(books);

        for (int i = 1; i < list.size(); i++) {

            Book key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    list.get(j).getBookId() > key.getBookId()) {

                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }

        return list;
    }

    // =====================================
    // MERGE SORT
    // =====================================

    public ArrayList<Book> mergeSort() {

        ArrayList<Book> list = new ArrayList<>(books);

        mergeSortHelper(list, 0, list.size() - 1);

        return list;
    }

    private void mergeSortHelper(
            ArrayList<Book> list, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSortHelper(list, left, mid);
            mergeSortHelper(list, mid + 1, right);

            merge(list, left, mid, right);
        }
    }

    private void merge(
            ArrayList<Book> list, int left, int mid, int right) {

        ArrayList<Book> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            if (list.get(i).getBookId()
                    <= list.get(j).getBookId()) {

                temp.add(list.get(i));
                i++;
            } else {

                temp.add(list.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(list.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(list.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    // =====================================
    // QUICK SORT
    // =====================================

    public ArrayList<Book> quickSort() {

        ArrayList<Book> list = new ArrayList<>(books);

        quickSortHelper(list, 0, list.size() - 1);

        return list;
    }

    private void quickSortHelper(
            ArrayList<Book> list, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(list, low, high);

            quickSortHelper(list, low, pivotIndex - 1);
            quickSortHelper(list, pivotIndex + 1, high);
        }
    }

    private int partition(
            ArrayList<Book> list, int low, int high) {

        int pivot = list.get(high).getBookId();
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (list.get(j).getBookId() <= pivot) {

                i++;

                Book temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        Book temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;
    }

    // =====================================
    // DISPLAY SORTED BOOKS
    // =====================================

    public void displaySortedBooks(ArrayList<Book> sortedBooks) {

        if (sortedBooks.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : sortedBooks) {
            book.displayInfo();
        }
    }

    // =====================================
    // COMPARE SORTING ALGORITHMS
    // =====================================

    public void compareSorts() {

        if (books.isEmpty()) {
            System.out.println("No books available for comparison.");
            return;
        }

        System.out.println("\n===== SORTING PERFORMANCE =====");

        long start;
        long end;

        // Bubble Sort
        ArrayList<Book> bubbleList = new ArrayList<>(books);
        start = System.nanoTime();
        bubbleList = bubbleSort();
        end = System.nanoTime();
        System.out.println("Bubble Sort: " + (end - start) + " ns");

        // Selection Sort
        ArrayList<Book> selectionList = new ArrayList<>(books);
        start = System.nanoTime();
        selectionList = selectionSort();
        end = System.nanoTime();
        System.out.println("Selection Sort: " + (end - start) + " ns");

        // Insertion Sort
        ArrayList<Book> insertionList = new ArrayList<>(books);
        start = System.nanoTime();
        insertionList = insertionSort();
        end = System.nanoTime();
        System.out.println("Insertion Sort: " + (end - start) + " ns");

        // Merge Sort
        ArrayList<Book> mergeList = new ArrayList<>(books);
        start = System.nanoTime();
        mergeList = mergeSort();
        end = System.nanoTime();
        System.out.println("Merge Sort: " + (end - start) + " ns");

        // Quick Sort
        ArrayList<Book> quickList = new ArrayList<>(books);
        start = System.nanoTime();
        quickList = quickSort();
        end = System.nanoTime();
        System.out.println("Quick Sort: " + (end - start) + " ns");
    }

    // =====================================
    // GET NUMBER OF BOOKS
    // =====================================

    public int getBookCount() {
        return books.size();
    }
}

