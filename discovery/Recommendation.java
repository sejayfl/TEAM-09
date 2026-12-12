package discovery;
import catalog.Book;

public class Recommendation{
   Book book;
   int score;
   
   public Recommendation(Book book,int score){
   this.book = book;
   this.score = score;
   }
}