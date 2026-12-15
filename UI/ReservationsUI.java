package UI;
import borrowing.BorrowingManager;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ReservationsUI{
   private BorrowingManager borrowing;
   private Scanner scan;

   public ReservationsUI(BorrowingManager borrowing, Scanner scan){
      this.borrowing = borrowing;
      this.scan = scan;
   }

   public void run(){
      while(true){
         System.out.println("\n===== RESERVATIONS =====");
         System.out.println("1 -> Add reservation"+
                            "\n2 -> Add priority request"+
                            "\n3 -> Undo last reservation"+
                            "\n0 -> Back");

         int option = readInt("Choose an option: ");

         switch(option){
            case 1:
               int readerId = readInt("Reader ID: ");
               int id = readInt("Accession number: ");
               System.out.println(borrowing.addReservation(readerId, id));
               break;
            case 2:
               int priorityReader = readInt("Reader ID: ");
               int priorityId = readInt("Accession number: ");
               int level = readInt("Priority level (1 or higher, higher = more urgent): ");
               System.out.println(borrowing.addPriorityRequest(priorityReader, priorityId, level));
               break;
            case 3:
               System.out.println(borrowing.undoLastReservation());
               break;
            case 0:
               System.out.println();
               return;
            default:
               System.out.println("\nInvalid input!\n");
         }
      }
   }

   private int readInt(String prompt){
      while(true){
         System.out.print(prompt);
         try{
            int value = scan.nextInt();
            scan.nextLine();
            return value;
         }catch(InputMismatchException e){
            System.out.println("\nInvalid input!\n");
            scan.nextLine();
         }
      }
   }
}
