public class Book{
String isbn;
String tittle;
String author;
boolean isAvailable;
int numberOfBooks;

  public Book(String isbn,String tittle,String author)
  {


this.isbn=isbn;
this.tittle=tittle;
this.author=author;
this.isAvailable= true ;

  
}

  public String toString()
  {
    return tittle + " by " + author + " [ ISB:" + isbn + " ]" + (isAvailable ? " -  Available " : " - Borrowed" ) ; 
  }


  
}
