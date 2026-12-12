
package catalog;

import java.util.ArrayList;
import java.util.Scanner;

public class CatalogMenu {

    private Catalog catalog;
    private Scanner sc;

    public CatalogMenu(Catalog catalog, Scanner sc) {
        this.catalog = catalog;
        this.sc = sc;
    }

    // For independent testing
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Catalog catalog = new Catalog();

        CatalogMenu menu = new CatalogMenu(catalog, sc);

        menu.addSampleBooks();
        menu.run();
    }

    public void run() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("         LIBRARY CATALOG");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Sort Books");
            System.out.println("5. Compare Sorting Algorithms");
            System.out.println("6. Display Books Using BST");
            System.out.println("0. Back to Main Menu");
            System.out.println("================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks(catalog.getAllBooks());
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    sortBooks();
                    break;

                case 5:
                    catalog.compareSorts();
                    break;

                case 6:
                    displayBooks(catalog.inOrderBooks());
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // SAMPLE BOOKS
    public void addSampleBooks() {

        catalog.addBook(new Book(
            101,
            "Noli Me Tangere",
            "Jose Rizal",
            makeTags("Classic", "Philippine Literature")
        ));

        catalog.addBook(new Book(
            105,
            "El Filibusterismo",
            "Jose Rizal",
            makeTags("Classic", "Historical")
        ));

        catalog.addBook(new Book(
            103,
            "The Little Prince",
            "Antoine de Saint-Exupery",
            makeTags("Fiction", "Adventure")
        ));
    }

    private ArrayList<String> makeTags(String... values) {

        ArrayList<String> tags = new ArrayList<>();

        for (String value : values) {
            tags.add(value);
        }

        return tags;
    }

    // ADD BOOK
    private void addBook() {

        System.out.println("\n===== ADD NEW BOOK =====");

        int id = readInt("Enter Book ID: ");

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty.");
            return;
        }

        System.out.print("Enter Tags separated by commas: ");
        String tagInput = sc.nextLine();

        ArrayList<String> tags = new ArrayList<>();

        String[] tagParts = tagInput.split(",");

        for (String tag : tagParts) {

            if (!tag.trim().isEmpty()) {
                tags.add(tag.trim());
            }
        }

        Book book = new Book(id, title, author, tags);

        if (catalog.addBook(book)) {
            System.out.println("Book successfully added!");
        } else {
            System.out.println("Book ID already exists.");
        }
    }

    // DISPLAY BOOKS
    private void displayBooks(Book[] books) {

        System.out.println("\n===== BOOK COLLECTION =====");

        if (books.length == 0) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {

            System.out.println("----------------------------");
            book.displayInfo();
        }

        System.out.println("----------------------------");
        System.out.println("Total Books: " + books.length);
    }

    // SEARCH BOOK
    private void searchBook() {

        if (catalog.getBookCount() == 0) {
            System.out.println("Catalog is empty.");
            return;
        }

        System.out.println("\n===== SEARCH BOOK =====");
        System.out.println("1. Sequential Search");
        System.out.println("2. Iterative Binary Search");
        System.out.println("3. Recursive Binary Search");
        System.out.println("4. Binary Search Tree");

        int choice = readInt("Choose search method: ");
        int id = readInt("Enter Book ID: ");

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
                System.out.println("Invalid search choice.");
                return;
        }

        if (result != null) {

            System.out.println("\nBook Found!");
            result.displayInfo();

        } else {

            System.out.println("Book not found.");
        }
    }

    // SORT BOOKS
    private void sortBooks() {

        if (catalog.getBookCount() == 0) {
            System.out.println("Catalog is empty.");
            return;
        }

        System.out.println("\n===== SORT BOOKS =====");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");

        int choice = readInt("Choose sorting method: ");

        Book[] sorted;

        switch (choice) {

            case 1:
                sorted = catalog.bubbleSort();
                break;

            case 2:
                sorted = catalog.selectionSort();
                break;

            case 3:
                sorted = catalog.insertionSort();
                break;

            case 4:
                sorted = catalog.mergeSort();
                break;

            case 5:
                sorted = catalog.quickSort();
                break;

            default:
                System.out.println("Invalid sorting choice.");
                return;
        }

        System.out.println("\nBooks sorted by Book ID:");
        displayBooks(sorted);
    }

    // VALIDATE INTEGER INPUT
    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }
}
