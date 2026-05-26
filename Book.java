public class Book {
    private int bookId;
    private String bookName;
    private String author;
     private boolean isAvailable;
    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isAvailable = true; 
}

  public int getBookId(){
    return bookId;
  }
  public boolean isAvailable(){
    return isAvailable;
  }
   public void setAvailable(boolean status) {
        isAvailable = status;
    }

    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author Name: " + author);

        if (isAvailable)
            System.out.println("Available");
        else
            System.out.println("Issued");
    }

}
