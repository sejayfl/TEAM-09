package borrowing;

import AllDataStructures.LinkedList;
import AllDataStructures.Queue;
import AllDataStructures.Stack;
import catalog.Book;
import catalog.Catalog;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.PriorityQueue;

public class Borrowing {
   public enum Status { PENDING, SERVED, CANCELLED }

   public static class Request {
      private final int readerId;
      private final int accession;
      private final int priorityLevel;
      private long sequence;
      private Status status = Status.PENDING;

      public Request(int readerId, int accession, int priorityLevel) {
         this.readerId = readerId;
         this.accession = accession;
         this.priorityLevel = priorityLevel;
      }

      public int getReaderId() { 
         return readerId; 
      }
      
      public int getAccession() { 
         return accession; 
      }
      
      public int getPriorityLevel() { 
         return priorityLevel; 
      }
      
      public Status getStatus() { 
         return status; 
      }

      @Override
      public String toString() {
         return "Request[reader=" + readerId + ", copy=" + accession + ", priority=" + priorityLevel + ", " + status + "]";
      }
   }

   private static class LoanRecord {
      final int readerId;
      final int accession;
      boolean returned;

      LoanRecord(int readerId, int accession) {
         this.readerId = readerId;
         this.accession = accession;
      }
   }

   private static final Comparator<Request> PRIORITY_ORDER = (a, b) -> {
      if (a.priorityLevel != b.priorityLevel) {
         return Integer.compare(b.priorityLevel, a.priorityLevel);
      }
      
      return Long.compare(a.sequence, b.sequence);
   };

   private static final int RESERVATION_LIMIT = 30;

   private final Catalog catalog;
   private final LinkedList<LoanRecord> history = new LinkedList<>();
   private final Map<Integer, LoanRecord> activeLoans = new HashMap<>();
   private final Map<Integer, Queue<Request>> reservations = new HashMap<>();
   private final Map<Integer, PriorityQueue<Request>> priorityRequests = new HashMap<>();
   private final Stack<Request> reservationActions = new Stack<>();
   private long nextSequence = 1;

   public Borrowing(Catalog catalog) {
      this.catalog = catalog;
   }

   public String borrowResource(int readerId, int id) {
      Book book = catalog.findByAccession(id);
      
      if (book == null) {
         return "Borrow failed: no copy with accession number " + id + ".";
      }

      LoanRecord current = activeLoans.get(id);
      
      if (current != null) {
         if (current.readerId == readerId) {
            return "Borrow failed: reader " + readerId + " already has \"" + book.getTitle() + "\".";
         }
         return "Borrow failed: \"" + book.getTitle() + "\" (copy " + id + ") is currently on loan. You can reserve it.";
      }

      Request waiting = nextPending(id);
      
      if (waiting != null && waiting.readerId != readerId) {
         return "Borrow failed: \"" + book.getTitle() + "\" is held for reader " + waiting.readerId + " who is next in line.";
      }
      
      if (waiting != null) {
         removeNextPending(id);
         waiting.status = Status.SERVED;
      }

      recordLoan(readerId, id);
      return "Reader " + readerId + " borrowed \"" + book.getTitle() + "\" (copy " + id + ").";
   }

   public String showHistory(int readerId) {
      StringBuilder sb = new StringBuilder();
      sb.append("Borrowing History: reader ").append(readerId);
      int count = 0;

      for (int i = 0; i < history.size(); i++) {
         LoanRecord rec = history.get(i);
         
         if (rec.readerId == readerId) {
            count++;
            Book book = catalog.findByAccession(rec.accession);
            String title = (book != null) ? book.getTitle() : "(unknown title)";
            sb.append("\n").append(count).append(". Copy ").append(rec.accession).append(" - ").append(title).append(" [").append(rec.returned ? "returned" : "on loan").append("]");
         }
      }

      if (count == 0) {
         sb.append("\nNo borrowing records for this reader.");
      }
      
      return sb.toString();
   }
   
   public String addReservation(int readerId, int id) {
      String problem = checkRequest(readerId, id);
      
      if (problem != null) {
         return problem;
      }
      
      ArrayList<Request> waiting = pendingReservations(id);   
            
      if (waiting.size() >= RESERVATION_LIMIT) {
         return "Reservation failed: copy " + id + " already has " + RESERVATION_LIMIT + " reservations waiting.";
      }

      Request request = new Request(readerId, id, 0);
      request.sequence = nextSequence++;

      reservations.get(id).enqueue(request);
      reservationActions.push(request);
      
      return "Reservation added: reader " + readerId + " for copy " + id + ".";
   }
   
   public String addPriorityRequest(Request request) {
      if (request == null) {
         return "Priority request failed: no request given.";
      }
      
      if (request.priorityLevel < 1) {
         return "Priority request failed: priority level must be 1 or higher.";
      }
      
      String problem = checkRequest(request.readerId, request.accession);
      
      if (problem != null) {
         return problem;
      }
      
      request.sequence = nextSequence++;
      request.status = Status.PENDING;

      priorityRequests.computeIfAbsent(request.accession, k -> new PriorityQueue<>(PRIORITY_ORDER)).add(request);
      reservationActions.push(request);

      return "Priority request added: reader " + request.readerId + " for copy " + request.accession + " (level " + request.priorityLevel + ").";
   }

   public String addPriorityRequest(int readerId, int id, int priorityLevel) {
      return addPriorityRequest(new Request(readerId, id, priorityLevel));
   }

   public String returnResource(int id) {
      Book book = catalog.findByAccession(id);
      
      if (book == null) {
         return "Return failed: no copy with accession number " + id + ".";
      }

      LoanRecord loan = activeLoans.remove(id);
      
      if (loan == null) {
         return "Return failed: copy " + id + " is not currently on loan.";
      }

      loan.returned = true;
      String message = "Copy " + id + " \"" + book.getTitle() + "\" returned by reader " + loan.readerId + ".";

      Request next = nextPending(id);
      
      if (next == null) {
         return message + "\nNo one is waiting. The copy is available.";
      }

      removeNextPending(id);
      next.status = Status.SERVED;
      recordLoan(next.readerId, id);

      return message + "\nCopy " + id + " was passed to reader " + next.readerId + (next.priorityLevel > 0 ? " (priority request)." : " (reservation).");
   }

   public String undoLastReservation() {
      while (!reservationActions.isEmpty()) {
         Request last = reservationActions.pop();

         if (last.status == Status.PENDING) {
            last.status = Status.CANCELLED;
            return "Undid request: reader " + last.readerId + " for copy " + last.accession + ".";
         }
      }
      return "Nothing to undo: no pending reservation found.";
   }

   public boolean isOnLoan(int id) {
      return activeLoans.containsKey(id);
   }

   public Map<Integer, ArrayList<Integer>> getHistoryByReader(){
      Map<Integer, ArrayList<Integer>> result = new LinkedHashMap<>();

      for(int i = 0; i < history.size(); i++){
         LoanRecord loan = history.get(i);
         if(!result.containsKey(loan.readerId)){
            result.put(loan.readerId, new ArrayList<>());
         }
         result.get(loan.readerId).add(loan.accession);
      }
      return result;
   }

   public ArrayList<Integer> getBorrowedAccessions(int readerId) {
      ArrayList<Integer> result = new ArrayList<>();
      
      for (int i = 0; i < history.size(); i++) {
         LoanRecord rec = history.get(i);
         
         if (rec.readerId == readerId) {
            result.add(rec.accession);
         }
      }
      
      return result;
   }

   public int pendingRequestCount(int id) {
      int count = pendingReservations(id).size();
      PriorityQueue<Request> pq = priorityRequests.get(id);
      
      if (pq != null) {
         for (Request r : pq) {
            if (r.status == Status.PENDING) {
               count++;
            }
         }
      }
      return count;
   }

   private String checkRequest(int readerId, int id) {
      Book book = catalog.findByAccession(id);
      
      if (book == null) {
         return "Request failed: no copy with accession number " + id + ".";
      }

      LoanRecord current = activeLoans.get(id);
      
      if (current == null) {
         return "Request failed: copy " + id + " is available, borrow it instead.";
      }
      
      if (current.readerId == readerId) {
         return "Request failed: reader " + readerId + " already has this copy.";
      }
      
      if (hasPendingRequest(readerId, id)) {
         return "Request failed: reader " + readerId + " already has a pending request for copy " + id + ".";
      }
      return null;
   }

   private boolean hasPendingRequest(int readerId, int id) {
      for (Request r : pendingReservations(id)) {
         if (r.readerId == readerId) {
            return true;
         }
      }

      PriorityQueue<Request> pq = priorityRequests.get(id);
      
      if (pq != null) {
         for (Request r : pq) {
            if (r.status == Status.PENDING && r.readerId == readerId) {
               return true;
            }
         }
      }
      return false;
   }

   private ArrayList<Request> pendingReservations(int id) {
      ArrayList<Request> pending = new ArrayList<>();
      Queue<Request> old = reservations.get(id);

      if (old != null) {
         while (!old.isEmpty()) {
            Request r = old.dequeue();
            
            if (r.status == Status.PENDING) {
               pending.add(r);
            }
         }
      }

      Queue<Request> fresh = new Queue<>();
      
      for (Request r : pending) {
         fresh.enqueue(r);
      }
      
      reservations.put(id, fresh);

      return pending;
   }

   private Request nextPending(int id) {
      PriorityQueue<Request> pq = priorityRequests.get(id);
      
      if (pq != null) {
         while (!pq.isEmpty() && pq.peek().status != Status.PENDING) {
            pq.poll();
         }
         
         if (!pq.isEmpty()) return pq.peek();
      }

      pendingReservations(id);
      return reservations.get(id).peek();
   }

   private void removeNextPending(int id) {
      PriorityQueue<Request> pq = priorityRequests.get(id);
      
      if (pq != null && !pq.isEmpty() && pq.peek().status == Status.PENDING) {
         pq.poll();
         return;
      }
      
      Queue<Request> q = reservations.get(id);
      if (q != null) {
         q.dequeue();
      }
      
   }

   private void recordLoan(int readerId, int id) {
      LoanRecord rec = new LoanRecord(readerId, id);
      history.add(rec);
      activeLoans.put(id, rec);
   }
}
