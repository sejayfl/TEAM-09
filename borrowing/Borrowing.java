package borrowing;
import AllDataStructures.*;

public class Borrowing{
   
   Stack<String> undo = new Stack<>();
   Queue<String> reservationQueue = new Queue<>();
   
   public void addReservation(String readerId, String bookId) {
   
      String reservation = readerId + "-" + bookId;
      
      reservationQueue.enqueue(reservation);
      undo.push(reservation);
      
      System.out.println ("Reservation request is received.");
   }

}