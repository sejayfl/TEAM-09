
package catalog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class CatalogMenu {

    private Catalog catalog;
    private Scanner sc;

    public CatalogMenu(Catalog catalog, Scanner sc) {
        this.catalog = catalog;
        this.sc = sc;
    }

    // =====================================
    // MAIN MENU
    // =====================================

    public void run() {

        int choice;

        do {

            System.out.println("\n========== CATALOG MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Sequential Search");
            System.out.println("4. BST Search");
            System.out.println("5. Iterative Binary Search");
            System.out.println("6. Recursive Binary Search");
            System.out.println("7. Sort Books");
            System.out.println("8. Compare Sorting Algorithms");
            System.out.println("9. Display Books Using BST");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    searchSequential();
                    break;

                case 4:
                    searchBST();
                    break;

                case 5:
                    searchIterativeBinary();
                    break;

                case 6:
                    searchRecursiveBinary();
                    break;

                case 7:
                    sortBooks();
                    break;

                case 8:
                    catalog.compareSorts();
                    break;

                case 9:
                    displayBSTBooks();
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }

    // =====================================
    // ADD BOOK
    // =====================================

    private void addBook() {

        System.out.println("\n===== ADD BOOK =====");

        System.out.print("Enter Book ID: ");
        int id = readInt();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();

        System.out.print("Enter Tags (separated by commas): ");
        String tagInput = sc.nextLine();

        ArrayList<String> tags = new ArrayList<>();

        for (String tag : tagInput.split(",")) {

            if (!tag.trim().isEmpty()) {
                tags.add(tag.trim());
            }
        }

        if (id <= 0 || title.isEmpty() || author.isEmpty()) {
            System.out.println("Invalid book information.");
            return;
        }

        Book book = new Book(id, title, author, tags);

        if (catalog.addBook(book)) {
            System.out.println("Book successfully added!");
        } else {
            System.out.println("Book ID already exists or book is invalid.");
        }
    }

    // =====================================
    // DISPLAY BOOKS
    // =====================================

    private void displayBooks() {

        System.out.println("\n===== BOOK COLLECTION =====");

        Book[] books = catalog.getAllBooks();

        if (books.length == 0) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
        }

        System.out.println("Total Books: " + catalog.getBookCount());
    }

    // =====================================
    // SEQUENTIAL SEARCH
    // =====================================

    private void searchSequential() {

        System.out.print("Enter Book ID to search: ");
        int id = readInt();

        Book result = catalog.sequentialSearch(id);

        displaySearchResult(result);
    }

    // =====================================
    // BST SEARCH
    // =====================================

    private void searchBST() {

        System.out.print("Enter Book ID to search: ");
        int id = readInt();

        Book result = catalog.searchBST(id);

        displaySearchResult(result);
    }

    // =====================================
    // ITERATIVE BINARY SEARCH
    // =====================================

    private void searchIterativeBinary() {

        System.out.print("Enter Book ID to search: ");
        int id = readInt();

        Book result = catalog.iterativeBinarySearch(id);

        displaySearchResult(result);
    }

    // =====================================
    // RECURSIVE BINARY SEARCH
    // =====================================

    private void searchRecursiveBinary() {

        System.out.print("Enter Book ID to search: ");
        int id = readInt();

        Book result = catalog.recursiveBinarySearch(id);

        displaySearchResult(result);
    }

    // =====================================
    // DISPLAY SEARCH RESULT
    // =====================================

    private void displaySearchResult(Book book) {

        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println("\nBook found!");
            book.displayInfo();
        }
    }

    // =====================================
    // SORT BOOKS
    // =====================================

    private void sortBooks() {

        System.out.println("\n===== SORT BOOKS =====");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");
        System.out.print("Choose sorting algorithm: ");

        int choice = readInt();

        Book[] sortedBooks;

        switch (choice) {

            case 1:
                sortedBooks = catalog.bubbleSort();
                break;

            case 2:
                sortedBooks = catalog.selectionSort();
                break;

            case 3:
                sortedBooks = catalog.insertionSort();
                break;

            case 4:
                sortedBooks = catalog.mergeSort();
                break;

            case 5:
                sortedBooks = catalog.quickSort();
                break;

            default:
                System.out.println("Invalid sorting choice.");
                return;
        }

        System.out.println("\n===== SORTED BOOKS =====");

        for (Book book : sortedBooks) {
            book.displayInfo();
        }
    }

    // =====================================
    // DISPLAY BST BOOKS
    // =====================================

    private void displayBSTBooks() {

        System.out.println("\n===== BST IN-ORDER DISPLAY =====");

        Book[] books = catalog.inOrderBooks();

        if (books.length == 0) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
        }
    }

    // =====================================
    // SAFE INTEGER INPUT
    // =====================================

    private int readInt() {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    // =====================================
    // STANDALONE TESTING
    // =====================================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Catalog catalog = new Catalog();

        CatalogMenu menu = new CatalogMenu(catalog, sc);

        menu.run();
    }
}
