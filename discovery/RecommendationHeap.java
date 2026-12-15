package discovery;

import java.util.NoSuchElementException;

/** One entry per candidate. Equal scores prefer the lower book ID. */
public class RecommendationHeap{
   private final Recommendation[] heap;
   private int size;

   public RecommendationHeap(int capacity){
      if(capacity < 0) throw new IllegalArgumentException("Negative capacity");
      heap = new Recommendation[capacity];
   }

   public boolean isEmpty(){
      return size == 0;
   }

   public int size(){
      return size;
   }

   private boolean higher(Recommendation a, Recommendation b){
      if(a.score != b.score) return a.score > b.score;
      return a.book.getBookId() < b.book.getBookId();
   }

   private void swap(int a, int b){
      Recommendation temp = heap[a];
      heap[a] = heap[b];
      heap[b] = temp;
   }

   public void insert(Recommendation entry){
      if(entry == null || entry.book == null) throw new IllegalArgumentException("Missing book");
      if(size == heap.length) throw new IllegalStateException("Heap full");
      int child = size;
      heap[size++] = entry;

      // Move the new entry up until its parent has higher or equal priority.
      while(child > 0){
         int parent = (child - 1) / 2;
         if(!higher(heap[child], heap[parent])) break;
         swap(child, parent);
         child = parent;
      }
   }

   public Recommendation peekMax(){
      if(isEmpty()) throw new NoSuchElementException("Empty heap");
      return heap[0];
   }

   public Recommendation removeMax(){
      Recommendation best = peekMax();
      size--;
      heap[0] = heap[size];
      heap[size] = null;

      // Restore the heap by following the higher-priority child.
      int parent = 0;
      while(parent < size / 2){
         int child = 2 * parent + 1;
         int right = child + 1;
         if(right < size && higher(heap[right], heap[child])) child = right;
         if(!higher(heap[child], heap[parent])) break;
         swap(parent, child);
         parent = child;
      }
      return best;
   }
}
