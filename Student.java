import java.util.ArrayList;

public class Student extends Person{
    private ArrayList<Integer> borrowedBooks;
    private String department;
    
    public Student(String name,int id,String department){
        super(name,id);
        this.department=department;
        this.borrowedBooks=new ArrayList<>();
    }

    public ArrayList<Integer> getBorrowedBooks(){
        return borrowedBooks;
    }
    public void borrowBook(int bookId){
        borrowedBooks.add(bookId);
        System.out.println("Book with ID "+bookId+" borrowed.");
    }

    public void returnBook(int bookId){
        if(borrowedBooks.remove(Integer.valueOf(bookId))){
            System.out.println("Book with ID "+bookId+" returned.");
        } else {
            System.out.println("Book with ID "+bookId+" not found in borrowed books.");
        }
    }
     @Override
    public void displayDetails() {

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Department: " + department);

        System.out.println("Borrowed Books: " + borrowedBooks);
    }
}