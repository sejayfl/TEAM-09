package discovery;

import catalog.Book;
import java.util.*;


public class ResourceGraph{
   private final Map<String, Set<String>> edges = new LinkedHashMap<>();

   static Set<String> topics(Book book){
      Set<String> result = new LinkedHashSet<>();
      for(String tag : book.getTags()){
         if(tag != null && !tag.isBlank()) result.add(tag.trim().toLowerCase(Locale.ROOT));
      }
      return result;
   }

   public void addBook(Book book){
      String id = "Book " + book.getBookId();
      if(edges.containsKey(id)) throw new IllegalArgumentException("Duplicate " + id);
      edges.put(id, new LinkedHashSet<>());
      for(String tag : topics(book)){
         String topic = "Tag " + tag;
         edges.get(id).add(topic);
         edges.computeIfAbsent(topic, key -> new LinkedHashSet<>()).add(id);
      }
   }

   private String start(int bookId){
      String id = "Book " + bookId;
      if(!edges.containsKey(id)) throw new IllegalArgumentException("Unknown " + id);
      return id;
   }

   public List<String> bfs(int bookId){
      List<String> order = new ArrayList<>();
      Set<String> seen = new HashSet<>();
      String first = start(bookId);
      order.add(first);
      seen.add(first);
      for(int front = 0; front < order.size(); front++){
         for(String next : edges.get(order.get(front))){
            if(seen.add(next)) order.add(next);
         }
      }
      return order;
   }

   public List<String> dfs(int bookId){
      Set<String> visited = new LinkedHashSet<>();
      visit(start(bookId), visited);
      return new ArrayList<>(visited);
   }

   private void visit(String vertex, Set<String> visited){
      if(!visited.add(vertex)) return;
      for(String next : edges.get(vertex)) visit(next, visited);
   }
}
