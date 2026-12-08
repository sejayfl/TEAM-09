package discovery;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Discovery{
   static Scanner scan = new Scanner(System.in);
   public void run(){
      int option = 0;
      
      while(true){
         System.out.println("\n\n>>>> DISCOVERY <<<<");
         System.out.println("1 -> Recommend from borrowing history  "+
                          "\n2 -> Find books similar to a chosen book"+
                          "\n0 -> Go back to Main Menu");
      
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
               userRecommendations();
               break;
            case 2:
               similarSelectedBook();
               break;
            case 0:
               System.out.println("\n");
               return;
            default:
               System.out.println("\nInvalid input!\n");
         }
      }
   }
   
   private void userRecommendations(){
      
   }
   
   private void similarSelectedBook(){
      String selectedTitle = "";
      System.out.print("Enter Title: ");
      selectedTitle = scan.nextLine();
      
      //validBookCheck(); -> do this later
      System.out.printf("Selected Title: %s",selectedTitle);
      
      if (selectedTitle.equalsIgnoreCase("Noli Me Tangere")){
         System.out.println("\nBook found!");
      }else{
         System.out.println("\nNot available!");
      }
   }
}