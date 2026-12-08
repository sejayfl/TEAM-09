package discovery;
import UI.MainMenu;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Discovery{
   static Scanner scan = new Scanner(System.in);
   public void run(){
      MainMenu menu = new MainMenu();
      int option = 0;
      System.out.println(">>>> DISCOVERY <<<<");
      
      while(true){
         System.out.println("1 -> Recommend from borrowing history  "+
                          "\n2 -> Find books similar to a chosen book"+
                          "\n0 -> Go back to Main Menu");
      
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
            case 0:
               System.out.println("Goodbye!");
               menu.run();
         }
      }
   }
}