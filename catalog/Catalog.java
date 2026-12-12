
package catalog;

public class Catalog {

    private BookLinkedList books;
    private BinarySearchTree bst;

    public Catalog() {

        books = new BookLinkedList();
        bst = new BinarySearchTree();
    }

    // ADD BOOK
    public boolean addBook(Book book) {

        if (book == null) {
            return false;
        }

        // Prevent duplicate IDs
        if (bst.search(book.getBookId()) != null) {
            return false;
        }

        books.add(book);
        bst.insert(book);

        return true;
    }

    // GET ALL BOOKS
    public Book[] getAllBooks() {
        return books.toArray();
    }

    // GET BOOK COUNT
    public int getBookCount() {
        return books.size();
    }

    // SEARCH BY ID USING LINKED LIST
    public Book sequentialSearch(int bookId) {
        return books.sequentialSearch(bookId);
    }

    // SEARCH USING BST
    public Book searchBST(int bookId) {
        return bst.search(bookId);
    }

    // ITERATIVE BINARY SEARCH
    public Book iterativeBinarySearch(int bookId) {

        Book[] arr = mergeSort(books.toArray());

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            if (arr[middle].getBookId() == bookId) {
                return arr[middle];
            }

            if (arr[middle].getBookId() < bookId) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return null;
    }

    // RECURSIVE BINARY SEARCH
    public Book recursiveBinarySearch(int bookId) {

        Book[] arr = mergeSort(books.toArray());

        return recursiveBinarySearch(
                arr, bookId, 0, arr.length - 1);
    }

    private Book recursiveBinarySearch(
            Book[] arr, int bookId, int left, int right) {

        if (left > right) {
            return null;
        }

        int middle = left + (right - left) / 2;

        if (arr[middle].getBookId() == bookId) {
            return arr[middle];
        }

        if (bookId < arr[middle].getBookId()) {

            return recursiveBinarySearch(
                    arr, bookId, left, middle - 1);
        }

        return recursiveBinarySearch(
                arr, bookId, middle + 1, right);
    }

    // BUBBLE SORT
    public Book[] bubbleSort() {

        Book[] arr = books.toArray();

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j].getBookId() > arr[j + 1].getBookId()) {
                    swap(arr, j, j + 1);
                }
            }
        }

        return arr;
    }

    // SELECTION SORT
    public Book[] selectionSort() {

        Book[] arr = books.toArray();

        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j].getBookId()
                        < arr[minIndex].getBookId()) {

                    minIndex = j;
                }
            }

            swap(arr, i, minIndex);
        }

        return arr;
    }

    // INSERTION SORT
    public Book[] insertionSort() {

        Book[] arr = books.toArray();

        for (int i = 1; i < arr.length; i++) {

            Book key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    arr[j].getBookId() > key.getBookId()) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        return arr;
    }

    // MERGE SORT
    public Book[] mergeSort() {

        return mergeSort(books.toArray());
    }

    private Book[] mergeSort(Book[] arr) {

        if (arr.length <= 1) {
            return arr;
        }

        int middle = arr.length / 2;

        Book[] left = new Book[middle];
        Book[] right = new Book[arr.length - middle];

        for (int i = 0; i < middle; i++) {
            left[i] = arr[i];
        }

        for (int i = middle; i < arr.length; i++) {
            right[i - middle] = arr[i];
        }

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private Book[] merge(Book[] left, Book[] right) {

        Book[] result = new Book[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i].getBookId() <= right[j].getBookId()) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }

    // QUICK SORT
    public Book[] quickSort() {

        Book[] arr = books.toArray();

        quickSort(arr, 0, arr.length - 1);

        return arr;
    }

    private void quickSort(Book[] arr, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private int partition(Book[] arr, int low, int high) {

        int pivot = arr[high].getBookId();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j].getBookId() <= pivot) {

                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    // SWAP
    private void swap(Book[] arr, int i, int j) {

        Book temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // DISPLAY BOOKS THROUGH BST
    public Book[] inOrderBooks() {
        return bst.inOrderBooks();
    }

    // COMPARE SORTING ALGORITHMS
    public void compareSorts() {

        Book[] original = books.toArray();

        if (original.length == 0) {
            System.out.println("Catalog is empty.");
            return;
        }

        System.out.println("\n===== SORTING COMPARISON =====");

        Book[] copy;
        long start;
        long end;

        copy = original.clone();
        start = System.nanoTime();
        bubbleSortArray(copy);
        end = System.nanoTime();
        System.out.println("Bubble Sort: " + (end - start) + " ns");

        copy = original.clone();
        start = System.nanoTime();
        selectionSortArray(copy);
        end = System.nanoTime();
        System.out.println("Selection Sort: " + (end - start) + " ns");

        copy = original.clone();
        start = System.nanoTime();
        insertionSortArray(copy);
        end = System.nanoTime();
        System.out.println("Insertion Sort: " + (end - start) + " ns");

        copy = original.clone();
        start = System.nanoTime();
        mergeSortArray(copy);
        end = System.nanoTime();
        System.out.println("Merge Sort: " + (end - start) + " ns");

        copy = original.clone();
        start = System.nanoTime();
        quickSort(copy, 0, copy.length - 1);
        end = System.nanoTime();
        System.out.println("Quick Sort: " + (end - start) + " ns");
    }

    private void bubbleSortArray(Book[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j].getBookId() > arr[j + 1].getBookId()) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    private void selectionSortArray(Book[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            int min = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j].getBookId() < arr[min].getBookId()) {
                    min = j;
                }
            }

            swap(arr, i, min);
        }
    }

    private void insertionSortArray(Book[] arr) {

        for (int i = 1; i < arr.length; i++) {

            Book key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getBookId() > key.getBookId()) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    private void mergeSortArray(Book[] arr) {

        Book[] sorted = mergeSort(arr.clone());

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sorted[i];
        }
    }
}
