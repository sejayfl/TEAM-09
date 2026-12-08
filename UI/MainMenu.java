package UI;
import discovery.Discovery;
import java.util.*;

public class MainMenu{
   static Scanner scan = new Scanner(System.in);

   public MainMenu(){
   }
   
   public void run(){
      Discovery rec = new Discovery();
      int option = 0;
      System.out.println("WELCOME TO LIBRARY AND DIGITAL ARCHIVE MANAGEMENT SYSTEM");
      
      while(true){
         System.out.println("1 -> Catalog  "+
                          "\n2 -> Reservations"+
                          "\n3 -> Borrowing & returns"+  
                          "\n4 -> Discovery & Recommendations"+
                          "\n0 -> Exit");
      
         System.out.print("Choose an option: ");
         try{
            option = scan.nextInt();
         }catch(InputMismatchException e){
            System.out.println("Invalid input!");
            scan.nextLine();
            continue;
         }
         
         switch(option){
            case 1:
               break;
            case 2:
               break;
            case 3:
               break;
            case 4:
               rec.run();
               break;
            case 0:
               System.out.println("Goodbye!");
               System.exit(0);
         }
      }
   }
}