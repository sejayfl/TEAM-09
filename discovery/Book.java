package discovery;

public class Book{
   int bookId;
   String title;
   String author;
   String[] tags;
   
   public Book(int bookId,String title,String author,String[] tags){
      this.bookId = bookId;
      this.title = title;
      this.author = author;
      this.tags = tags;
   }
}