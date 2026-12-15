package UI;

import data.SampleData;
import borrowing.Borrowing;
import catalog.Catalog;
import data.SampleData;
import java.util.*;

public class MainMenu{
   static Scanner scan = new Scanner(System.in);

   public MainMenu(){
   }
   
   public void run(){
      Catalog catalog = new Catalog();
      CatalogMenu catalogMenu = new CatalogMenu(catalog, scan);
      Borrowing borrowing = new Borrowing(catalog);
      
      SampleData.load(catalog, borrowing);
      
      BorrowingUI borrowingMenu = new BorrowingUI(borrowing, scan);
      ReservationsUI reservationMenu = new ReservationsUI(borrowing, scan);
      
      DiscoveryUI discoveryMenu = new DiscoveryUI(catalog, borrowing, scan);

      int option = 0;
            
      while(true){
         System.out.println(">>>> DIGITAL LIBRARY AND ARCHIVE MANAGEMENT SYSTEM <<<<");
         System.out.println("1 -> Catalog  "+
                            "\n2 -> Reservations"+
                            "\n3 -> Borrowing & returns"+  
                            "\n4 -> Discovery & Recommendations"+
                            "\n0 -> Exit");
      
         System.out.print("Choose an option: ");
         try{
            option = scan.nextInt();
            scan.nextLine();
         }catch(InputMismatchException e){
            System.out.println("\nInvalid input!\n");
            scan.nextLine();
            continue;
         }
         
         switch(option){
            case 1:
               catalogMenu.run();
            break;
            case 2:
                reservationMenu.run();
               break;
            case 3:
                borrowingMenu.run();
               break;
            case 4:
               discoveryMenu.run();
               break;
            case 0:
               System.out.println("Goodbye!");
               System.exit(0);
               break;
            default:
               System.out.println("\nInvalid input!\n");
         }
      }
   }
}