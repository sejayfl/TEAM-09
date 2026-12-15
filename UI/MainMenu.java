package UI;
import discovery.Discovery;
import catalog.CatalogMenu;
import catalog.Catalog;
import java.util.*;

public class MainMenu{
   static Scanner scan = new Scanner(System.in);

   public MainMenu(){
   }
   
   public void run(){
      Discovery rec = new Discovery();
      Catalog catalog = new Catalog();
      CatalogMenu catalogMenu = new CatalogMenu(catalog, scan);
      
      int option = 0;
            
      while(true){
         System.out.println("WELCOME TO LIBRARY AND DIGITAL ARCHIVE MANAGEMENT SYSTEM");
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
               break;
            case 3:
               break;
            case 4:
               rec.run(catalog.getBooks());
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