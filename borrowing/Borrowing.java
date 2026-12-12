package borrowing;
import AllDataStructures.*;

public class Borrowing{
   Stack<String> undo = new Stack<>();
   Queue<String> reservationQueue = new Queue<>();
   
   public void addReservation(String readerId, String bookId) {
      String reservation = readerId + "-" + bookId;
      
      if (undo.isFull() || reservationQueue.isFull()) {
        System.out.println("Cannot add reservation. Data structure is full.");
        return;
    }

      reservationQueue.enqueue(reservation);
      undo.push(reservation);
      
      System.out.println ("Reservation request is received.");
   }
   
   public void undoLastReservation() {
      if (undo.isEmpty() || reservationQueue.isEmpty()) {
         System.out.println("No pending reservations to undo.");
         return;
      }

      reservationQueue.removeRear();
      undo.pop();
   
   }

}