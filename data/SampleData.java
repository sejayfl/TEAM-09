package data;

import borrowing.Borrowing;
import catalog.Book;
import catalog.Catalog;
import java.util.ArrayList;
import java.util.Arrays;

public class SampleData{
   public static void load(Catalog catalog, Borrowing borrowing){
      if(!catalog.isEmpty()){
         return;
      }

      add(catalog, 115, "The Hobbit", "J.R.R. Tolkien", "Fantasy", "Adventure");
      add(catalog, 108, "Animal Farm", "George Orwell", "Politics", "Satire");
      add(catalog, 123, "The Time Machine", "H.G. Wells", "Science Fiction", "Adventure");
      add(catalog, 104, "The Woman Who Had Two Navels", "Nick Joaquin", "Philippines", "Historical");
      add(catalog, 112, "Emma", "Jane Austen", "Romance", "Satire");
      add(catalog, 119, "The Hound of the Baskervilles", "Arthur Conan Doyle", "Mystery", "Crime");
      add(catalog, 127, "The Old Man and the Sea", "Ernest Hemingway", "Adventure");
      add(catalog, 102, "El Filibusterismo", "Jose Rizal", "Philippines", "Historical", "Politics");
      add(catalog, 106, "Macbeth", "William Shakespeare", "Tragedy", "Politics");
      add(catalog, 110, "Murder on the Orient Express", "Agatha Christie", "Mystery", "Crime");
      add(catalog, 114, "A Tale of Two Cities", "Charles Dickens", "Historical", "Tragedy");
      add(catalog, 117, "Frankenstein", "Mary Shelley", "Science Fiction", "Horror");
      add(catalog, 121, "The Adventures of Tom Sawyer", "Mark Twain", "Adventure", "Coming of Age");
      add(catalog, 125, "The Great Gatsby", "F. Scott Fitzgerald", "Tragedy", "Romance");
      add(catalog, 129, "The Prince and the Pauper", "Mark Twain", "Historical", "Adventure");
      add(catalog, 101, "Noli Me Tangere", "Jose Rizal", "Philippines", "Historical", "Politics");
      add(catalog, 103, "Manila, My Manila", "Nick Joaquin", "Philippines", "Historical");
      add(catalog, 105, "Romeo and Juliet", "William Shakespeare", "Romance", "Tragedy");
      add(catalog, 107, "1984", "George Orwell", "Dystopian", "Politics");
      add(catalog, 109, "And Then There Were None", "Agatha Christie", "Crime", "Mystery");
      add(catalog, 111, "Pride and Prejudice", "Jane Austen", "Romance", "Satire");
      add(catalog, 113, "Great Expectations", "Charles Dickens", "Coming of Age", "Historical");
      add(catalog, 116, "The Fellowship of the Ring", "J.R.R. Tolkien", "Adventure", "Fantasy");
      add(catalog, 118, "The Last Man", "Mary Shelley", "Science Fiction", "Dystopian");
      add(catalog, 120, "A Study in Scarlet", "Arthur Conan Doyle", "Mystery", "Crime");
      add(catalog, 122, "Adventures of Huckleberry Finn", "Mark Twain", "Adventure", "Satire");
      add(catalog, 124, "The War of the Worlds", "H.G. Wells", "Science Fiction", "Horror");
      add(catalog, 126, "This Side of Paradise", "F. Scott Fitzgerald", "Coming of Age", "Romance");
      add(catalog, 128, "A Farewell to Arms", "Ernest Hemingway", "Romance", "Tragedy");
      add(catalog, 130, "The Elements of Style", "William Strunk Jr.", "Writing");


      loadReader(borrowing, 1, 104, 101);
      loadReader(borrowing, 2, 107, 115);
      loadReader(borrowing, 3, 119, 110);
      loadReader(borrowing, 4, 113, 111);
      loadReader(borrowing, 5, 125, 117);

      borrowing.addReservation(2, 101);
      borrowing.addReservation(3, 101);
      borrowing.addReservation(1, 115);
      borrowing.addReservation(4, 110);
      borrowing.addReservation(5, 111);

      borrowing.addPriorityRequest(4, 101, 2);
      borrowing.addPriorityRequest(5, 101, 3);
      borrowing.addPriorityRequest(3, 117, 1);
   }

   private static void add(Catalog catalog, int id, String title, String author, String... tags){
      ArrayList<String> bookTags = new ArrayList<>(Arrays.asList(tags));
      catalog.addResource(new Book(id, title, author, bookTags));
   }

   private static void loadReader(Borrowing borrowing, int readerId, int pastId, int currentId){
      borrowing.borrowResource(readerId, pastId);
      borrowing.returnResource(pastId);
      borrowing.borrowResource(readerId, currentId);
   }
}
