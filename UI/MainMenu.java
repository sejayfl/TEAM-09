package UI;
import java.util.Scanner;

public class MainMenu{
   static Scanner scan = new Scanner(System.in);

   public MainMenu(){
   }
   
   public void run(){
      int option = 0;
      System.out.println("WELCOME TO LIBRARY AND DIGITAL ARCHIVE MANAGEMENT SYSTEM");
      
      while(true){
         System.out.println("Choose an option: ");
         //try{
            option = scan.nextInt();
         //}catch(exception e){
            System.out.println("Invalid input!");
         //}
      }
   }
}