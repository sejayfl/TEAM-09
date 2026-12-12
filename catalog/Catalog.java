
package catalog;

import AllDataStructures.LinkedList;

public class Catalog {

    private LinkedList<Book> books;
    private BinarySearchTree bst;

    public Catalog() {
        books = new LinkedList<>();
        bst = new BinarySearchTree();
    }

    // =====================================
    // ADD BOOK
    // =====================================

    public boolean addBook(Book book) {

        if (book == null) {
            return false;
        }

        // Check for duplicate book ID
        if (bst.search(book.getBookId()) != null) {
            return false;
        }

        books.add(book);
        bst.insert(book);

        return true;
    }

    // =====================================
    // GET ALL BOOKS
    // =====================================

    public Book[] getAllBooks() {

        Book[] result = new Book[books.size()];

        for (int i = 0; i < books.size(); i++) {
            result[i] = books.get(i);
        }

        return result;
    }

    public LinkedList<Book> getBooks() {
    return books;
    }

    public int getBookCount() {
        return books.size();
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    // =====================================
    // SEQUENTIAL SEARCH
    // =====================================

    public Book sequentialSearch(int bookId) {

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // =====================================
    // BINARY SEARCH TREE SEARCH
    // =====================================

    public Book searchBST(int bookId) {
        return bst.search(bookId);
    }

    public Book[] inOrderBooks() {
        return bst.inOrderBooks();
    }

    // =====================================
    // ITERATIVE BINARY SEARCH
    // =====================================

    public Book iterativeBinarySearch(int bookId) {

        Book[] sortedBooks = mergeSort(getAllBooks());

        int left = 0;
        int right = sortedBooks.length - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            int currentId = sortedBooks[middle].getBookId();

            if (currentId == bookId) {
                return sortedBooks[middle];
            }

            if (bookId < currentId) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        return null;
    }

    // =====================================
    // RECURSIVE BINARY SEARCH
    // =====================================

    public Book recursiveBinarySearch(int bookId) {

        Book[] sortedBooks = mergeSort(getAllBooks());

        return recursiveBinarySearch(
            sortedBooks, bookId, 0, sortedBooks.length - 1
        );
    }

    private Book recursiveBinarySearch(
        Book[] books, int bookId, int left, int right) {

        if (left > right) {
            return null;
        }

        int middle = left + (right - left) / 2;

        int currentId = books[middle].getBookId();

        if (currentId == bookId) {
            return books[middle];
        }

        if (bookId < currentId) {
            return recursiveBinarySearch(
                books, bookId, left, middle - 1
            );
        }

        return recursiveBinarySearch(
            books, bookId, middle + 1, right
        );
    }

    // =====================================
    // BUBBLE SORT
    // =====================================

    public Book[] bubbleSort(Book[] input) {

        Book[] result = input.clone();

        for (int i = 0; i < result.length - 1; i++) {

            for (int j = 0; j < result.length - i - 1; j++) {

                if (result[j].getBookId() > result[j + 1].getBookId()) {

                    Book temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }

        return result;
    }

    public Book[] bubbleSort() {
        return bubbleSort(getAllBooks());
    }

    // =====================================
    // SELECTION SORT
    // =====================================

    public Book[] selectionSort(Book[] input) {

        Book[] result = input.clone();

        for (int i = 0; i < result.length - 1; i++) {

            int minimum = i;

            for (int j = i + 1; j < result.length; j++) {

                if (result[j].getBookId()
                    < result[minimum].getBookId()) {

                    minimum = j;
                }
            }

            Book temp = result[i];
            result[i] = result[minimum];
            result[minimum] = temp;
        }

        return result;
    }

    public Book[] selectionSort() {
        return selectionSort(getAllBooks());
    }

    // =====================================
    // INSERTION SORT
    // =====================================

    public Book[] insertionSort(Book[] input) {

        Book[] result = input.clone();

        for (int i = 1; i < result.length; i++) {

            Book current = result[i];
            int j = i - 1;

            while (j >= 0 &&
                result[j].getBookId() > current.getBookId()) {

                result[j + 1] = result[j];
                j--;
            }

            result[j + 1] = current;
        }

        return result;
    }

    public Book[] insertionSort() {
        return insertionSort(getAllBooks());
    }

    // =====================================
    // MERGE SORT
    // =====================================

    public Book[] mergeSort(Book[] input) {

        Book[] result = input.clone();

        mergeSortRecursive(result, 0, result.length - 1);

        return result;
    }

    public Book[] mergeSort() {
        return mergeSort(getAllBooks());
    }

    private void mergeSortRecursive(Book[] books, int left, int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSortRecursive(books, left, middle);
            mergeSortRecursive(books, middle + 1, right);

            merge(books, left, middle, right);
        }
    }

    private void merge(Book[] books, int left, int middle, int right) {

        int n1 = middle - left + 1;
        int n2 = right - middle;

        Book[] leftArray = new Book[n1];
        Book[] rightArray = new Book[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = books[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = books[middle + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (leftArray[i].getBookId()
                <= rightArray[j].getBookId()) {

                books[k] = leftArray[i];
                i++;

            } else {

                books[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            books[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            books[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // =====================================
    // QUICK SORT
    // =====================================

    public Book[] quickSort(Book[] input) {

        Book[] result = input.clone();

        quickSortRecursive(result, 0, result.length - 1);

        return result;
    }

    public Book[] quickSort() {
        return quickSort(getAllBooks());
    }

    private void quickSortRecursive(Book[] books, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(books, low, high);

            quickSortRecursive(books, low, pivotIndex - 1);
            quickSortRecursive(books, pivotIndex + 1, high);
        }
    }

    private int partition(Book[] books, int low, int high) {

        int pivot = books[high].getBookId();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (books[j].getBookId() <= pivot) {

                i++;

                Book temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }

        Book temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;

        return i + 1;
    }

    // =====================================
    // COMPARE SORTING ALGORITHMS
    // =====================================

    public void compareSorts() {

        Book[] original = getAllBooks();

        if (original.length == 0) {
            System.out.println("No books available to sort.");
            return;
        }

        System.out.println("\n===== SORTING COMPARISON =====");

        compareOneSort("Bubble Sort", original, 1);
        compareOneSort("Selection Sort", original, 2);
        compareOneSort("Insertion Sort", original, 3);
        compareOneSort("Merge Sort", original, 4);
        compareOneSort("Quick Sort", original, 5);
    }

    private void compareOneSort(String name, Book[] original, int choice) {

        Book[] copy = original.clone();

        long start = System.nanoTime();

        switch (choice) {

            case 1:
                bubbleSort(copy);
                break;

            case 2:
                selectionSort(copy);
                break;

            case 3:
                insertionSort(copy);
                break;

            case 4:
                mergeSort(copy);
                break;

            case 5:
                quickSort(copy);
                break;
        }

        long end = System.nanoTime();

        double time = (end - start) / 1_000_000.0;

        System.out.printf("%-18s : %.6f ms%n", name, time);
    }
}
