package UI;

import borrowing.Borrowing;
import catalog.Book;
import catalog.Catalog;
import discovery.Discovery;
import discovery.Recommendation;
import java.util.*;

public class DiscoveryUI{
   private final Discovery discovery = new Discovery();
   private final Catalog catalog;
   private final Borrowing borrowing;
   private final Scanner scan;

   public DiscoveryUI(Catalog catalog, Borrowing borrowing, Scanner scan){
      this.catalog = catalog;
      this.borrowing = borrowing;
      this.scan = scan;
   }

   public void run(){
      discovery.loadBooks(catalog.getBooks());

      while(true){
         System.out.println("\n>>>> DISCOVERY <<<<");
         System.out.println("1 -> Recommendations for all borrowers");
         System.out.println("2 -> Find books similar to a chosen book");
         System.out.println("3 -> Explore related books by topic (BFS)");
         System.out.println("4 -> Explore related books by topic (DFS)");
         System.out.println("0 -> Back to Main Menu");
         System.out.print("Choose an option: ");
         if(!scan.hasNextLine()) return;
         String option = scan.nextLine().trim();
         if(option.equals("0")){
            System.out.println("\n");
            return;
         } 
         if(catalog.isEmpty()){
            System.out.println("Add books in Catalog first.");
            continue;
         }

         switch(option){
            case "1":
               userRecommendations();
               break;
            case "2":
               Book selected = selectBook();
               if(selected != null){
                  showRecommendations(selected, Collections.emptySet());
               }
               break;
            case "3":
            case "4":
               Book start = selectBook();
               if(start == null) break;
               int id = start.getBookId();
               List<String> order = option.equals("3") ? discovery.bfs(id) : discovery.dfs(id);
               System.out.println("Visit order: " + String.join(" -> ", order));
               break;
            default:
               System.out.println("Invalid input!");
         }
      }
   }

   private Book selectBook(){
      System.out.print("Enter book ID or full title: ");
      if(!scan.hasNextLine()) return null;
      String input = scan.nextLine().trim();
      List<Book> matches = discovery.findBooks(input);
      if(matches.isEmpty()){
         System.out.println("Does not exist in the Catalog!");
         return null;
      }
      if(matches.size() > 1){
         System.out.println("Multiple copies. Select by book ID.");
         for(Book book : matches) System.out.println(book);
         return null;
      }
      return matches.get(0);
   }

   private void userRecommendations(){
      Map<Integer, ArrayList<Integer>> history = borrowing.getHistoryByReader();
      if(history.isEmpty()){
         System.out.println("No borrowing history yet.");
         return;
      }

      for(int readerId : history.keySet()){
         ArrayList<Integer> loans = history.get(readerId);
         int latestId = loans.get(loans.size() - 1);
         Book latest = catalog.findByAccession(latestId);
         System.out.println("\nReader " + readerId);
         if(latest == null){
            System.out.println("Latest book missing from catalog.");
            continue;
         }
         showRecommendations(latest, new HashSet<>(loans));
      }
   }

   private void showRecommendations(Book selected, Set<Integer> read){
      List<Recommendation> matches = discovery.recommend(selected, read);
      System.out.println("Based on " + selected.getTitle());
      if(matches.isEmpty()) System.out.println("No similar books in catalog.");
      for(Recommendation match : matches){
         System.out.printf("%s | Score: %d | %s%n", match.getBook().getTitle(),
               match.getScore(), discovery.explain(selected, match.getBook()));
      }
   }
}
