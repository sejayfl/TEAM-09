package discovery;

import catalog.Book;

public class Recommendation{
   final Book book;
   final int score;

   public Recommendation(Book book, int score){
      this.book = book;
      this.score = score;
   }

   public Book getBook(){
      return book;
   }

   public int getScore(){
      return score;
   }
}
