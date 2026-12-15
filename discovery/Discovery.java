package discovery;

import AllDataStructures.LinkedList;
import catalog.Book;
import java.util.*;

public class Discovery{
   private final Map<Integer, Book> books = new LinkedHashMap<>();
   private ResourceGraph graph = new ResourceGraph();

   public void loadBooks(LinkedList<Book> catalog){
      books.clear();
      graph = new ResourceGraph();
      for(int i = 0; i < catalog.size(); i++){
         Book book = catalog.get(i);
         books.put(book.getBookId(), book);
         graph.addBook(book);
      }
   }

   public List<Book> findBooks(String input){
      List<Book> matches = new ArrayList<>();
      for(Book book : books.values()){
         if(input.equals(String.valueOf(book.getBookId()))) return List.of(book);
         if(book.getTitle().equalsIgnoreCase(input)) matches.add(book);
      }
      return matches;
   }

   public List<String> bfs(int id){
      return graph.bfs(id);
   }

   public List<String> dfs(int id){
      return graph.dfs(id);
   }

   public List<Recommendation> recommend(Book selected, Set<Integer> read){
      RecommendationHeap heap = new RecommendationHeap(books.size());
      for(Book candidate : books.values()){
         int id = candidate.getBookId();
         if(id == selected.getBookId() || read.contains(id)) continue;
         int score = scoreCandidate(selected, candidate);
         if(score > 0) heap.insert(new Recommendation(candidate, score));
      }

      List<Recommendation> matches = new ArrayList<>();
      while(!heap.isEmpty()){
         matches.add(heap.removeMax());
      }
      return matches;
   }

   public String explain(Book selected, Book candidate){
      List<String> reasons = new ArrayList<>();
      if(sameAuthor(selected, candidate)) reasons.add("same author (+2)");
      for(String tag : sharedTags(selected, candidate)) reasons.add(tag + " (+1)");
      return String.join(", ", reasons);
   }

   private boolean sameAuthor(Book a, Book b){
      return a.getAuthor().trim().equalsIgnoreCase(b.getAuthor().trim());
   }

   private Set<String> sharedTags(Book a, Book b){
      Set<String> tags = ResourceGraph.topics(a);
      tags.retainAll(ResourceGraph.topics(b));
      return tags;
   }

   public int scoreCandidate(Book selected, Book candidate){
      int authorPoints = sameAuthor(selected, candidate) ? 2 : 0;
      return authorPoints + sharedTags(selected, candidate).size();
   }
}
