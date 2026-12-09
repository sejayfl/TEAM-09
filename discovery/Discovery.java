package discovery;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Discovery{

   ////////////////////////////////////// DELETE LATER   
   public static void main(String[] args) {
    new Discovery().run();
   }
   ////////////////////////////////////// DELETE LATER  
   
   static Scanner scan = new Scanner(System.in);
   public void run(){
      int option = 0;

      
      Book[] books = new Book[5];
      books[0] = new Book(101,"Noli me tangere","Jose Rizal",new String[]{"historical","tragedy"});
      books[1] = new Book(102,"El filibusterismo","Jose Rizal",new String[]{"historical","tragedy"});
      books[2] = new Book(103,"The Fifth Season","N.K. Jemisin",new String[]{"fantasy","dystopian"});
      books[3] = new Book(104,"Atonement","Ian McEwan",new String[]{"historical","tragedy"});
      books[4] = new Book(105,"The Warmth of Other Suns","Isabel Wilkerson",new String[]{"historical","nonfiction"});
      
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
               selectBook(books);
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
   
   private void selectBook(Book[] books){
      int index = -1;
      String selectedTitle = "";
      
      System.out.print("Enter Title: ");
      selectedTitle = scan.nextLine();
      
      System.out.printf("\nSelected Title: %s\n",selectedTitle);
      
      
      for (int i = 0;i <books.length;i++){
         if (selectedTitle.equalsIgnoreCase(books[i].title)){
           index = i;
           break;
         }
      }
      
      if(index != -1){
         similarSelectedBook(books[index], books);
      }else{
         System.out.println("\n\nDoes not exist in the Catalog!");
         return;
      }
   }
   
   private void similarSelectedBook(Book selectedBook, Book[] books){
      boolean recommended = false;
      int index = 0;
      
      Recommendation[] recs = new Recommendation[books.length];
      
      for(Book book : books){
         if(book != null && book.bookId != selectedBook.bookId){
            recs[index] = new Recommendation(book,scoreCandidate(selectedBook,book));
            System.out.printf("\nBook: %-30s | Score: %d ",book.title,scoreCandidate(selectedBook,book));
            index++;
         }   
      }
      orderRecommendation(recs, index);
      System.out.print("\nSimilar books: ");
      for(Recommendation order : recs){
         if(order != null && order.score != 0){
         System.out.printf( "-> "+ order.book.title );
         recommended = true;
         }
      }
      if(!recommended)System.out.print("-> No Similar books in catalog ");
   }
   
   public int scoreCandidate(Book selectedBook,Book book){
      int score = 0;
      if(selectedBook.author.equalsIgnoreCase(book.author)){
         score += 2;
      }
      for(String tag : book.tags){
         for(String selectedTag : selectedBook.tags){
            if(tag.equalsIgnoreCase(selectedTag)){
               score++;
            }
         }
      }
      
      return score;
   }
   
   public void orderRecommendation(Recommendation[] recs, int index){
      
      for(int i =0; i < index-1;i++){
         for(int j = 0; j < index-1;j++){
            if(recs[j].score < recs[j+1].score){
               Recommendation temp = recs[j];
               recs[j] = recs[j+1];
               recs[j+1] = temp;
            }
         }
      }
   }
}