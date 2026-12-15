package UI;
import borrowing.BorrowingManager;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BorrowingUI{
   private BorrowingManager borrowing;
   private Scanner scan;

   public BorrowingUI(BorrowingManager borrowing, Scanner scan){
      this.borrowing = borrowing;
      this.scan = scan;
   }

   public void run(){
      while(true){
         System.out.println("BORROWING AND RETURNS");
         System.out.println("1 -> Borrow a resource"+
                            "\n2 -> Return a resource"+
                            "\n3 -> Show reader history"+
                            "\n0 -> Back");

         int option = readInt("Choose an option: ");

         switch(option){
            case 1:
               int readerId = readInt("Reader ID: ");
               int id = readInt("Accession number: ");
               System.out.println(borrowing.borrowResource(readerId, id));
               break;
            case 2:
               int returnId = readInt("Accession number: ");
               System.out.println(borrowing.returnResource(returnId));
               break;
            case 3:
               int historyReader = readInt("Reader ID: ");
               System.out.println(borrowing.showHistory(historyReader));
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
