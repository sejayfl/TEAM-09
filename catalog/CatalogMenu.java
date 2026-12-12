
package catalog;

import java.util.ArrayList;
import java.util.Scanner;

public class CatalogMenu {

    private Catalog catalog;
    private Scanner sc;

    public CatalogMenu() {
        catalog = new Catalog();
        sc = new Scanner(System.in);

        // Sample books
        catalog.addBook(new Book(
            101, "Noli Me Tangere", "Jose Rizal",
            new ArrayList<>(java.util.Arrays.asList("History", "Classic"))
        ));

        catalog.addBook(new Book(
            105, "El Filibusterismo", "Jose Rizal",
            new ArrayList<>(java.util.Arrays.asList("History", "Novel"))
        ));

        catalog.addBook(new Book(
            103, "The Little Prince", "Antoine de Saint-Exupery",
            new ArrayList<>(java.util.Arrays.asList("Fantasy", "Adventure"))
        ));
    }

    public void run() {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       LIBRARY CATALOG");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Sort Books");
            System.out.println("5. Compare Sorting Algorithms");
            System.out.println("6. Display Books Using BST");
            System.out.println("0. Exit");
            System.out.println("================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    catalog.displayBooks();
                    break;

                case 3:
                    searchMenu();
                    break;

                case 4:
                    sortMenu();
                    break;

                case 5:
                    catalog.compareSorts();
                    break;

                case 6:
                    catalog.searchBST(0); // No search is performed here.
                    System.out.println("\nBooks in accession-number order:");
                    catalog.displaySortedBooks(catalog.inOrderBooks());
                    break;

                case 0:
                    System.out.println("Exiting Catalog...");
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

        System.out.println("\n===== ADD NEW BOOK =====");

        int id = readInt("Enter accession number: ");

        System.out.print("Enter book title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter author: ");
        String author = sc.nextLine().trim();

        System.out.print("Enter tags separated by commas: ");
        String tagInput = sc.nextLine();

        if (title.isEmpty() || author.isEmpty() || tagInput.trim().isEmpty()) {
            System.out.println("Book information cannot be empty.");
            return;
        }

        ArrayList<String> tags = new ArrayList<>();

        String[] tagArray = tagInput.split(",");

        for (String tag : tagArray) {
            if (!tag.trim().isEmpty()) {
                tags.add(tag.trim());
            }
        }

        if (id <= 0 || tags.isEmpty()) {
            System.out.println("Invalid accession number or tags.");
            return;
        }

        Book book = new Book(id, title, author, tags);

        catalog.addBook(book);
    }

    // =====================================
    // SEARCH MENU
    // =====================================

    private void searchMenu() {

        System.out.println("\n===== SEARCH BOOK =====");
        System.out.println("1. Sequential Search");
        System.out.println("2. Iterative Binary Search");
        System.out.println("3. Recursive Binary Search");
        System.out.println("4. Binary Search Tree Search");

        int choice = readInt("Choose search method: ");
        int id = readInt("Enter accession number: ");

        Book result = null;

        switch (choice) {

            case 1:
                result = catalog.sequentialSearch(id);
                break;

            case 2:
                result = catalog.iterativeBinarySearch(id);
                break;

            case 3:
                result = catalog.recursiveBinarySearch(id);
                break;

            case 4:
                result = catalog.searchBST(id);
                break;

            default:
                System.out.println("Invalid search option.");
                return;
        }

        if (result != null) {
            System.out.println("\nBook found!");
            result.displayInfo();
        } else {
            System.out.println("Book not found.");
        }
    }

    // =====================================
    // SORT MENU
    // =====================================

    private void sortMenu() {

        System.out.println("\n===== SORT BOOKS =====");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");

        int choice = readInt("Choose sorting algorithm: ");

        ArrayList<Book> sortedBooks;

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
                System.out.println("Invalid sorting option.");
                return;
        }

        System.out.println("\nBooks sorted by accession number:");
        catalog.displaySortedBooks(sortedBooks);
    }

    // =====================================
    // INPUT VALIDATION
    // =====================================

    private int readInt(String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    public static void main(String[] args) {

        CatalogMenu menu = new CatalogMenu();
        menu.run();
    }
}
