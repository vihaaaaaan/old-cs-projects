import com.gigamonkeys.bhs.assignments.Book;
public class Author{
  private String name;
  private Book[] books;
  public Author(String name, Book[] books){
    this.name=name;
    this.books=books;
  }
  public Author(Book[] books){
    this.books=books;
    this.name="Anonymous";
  }
}
