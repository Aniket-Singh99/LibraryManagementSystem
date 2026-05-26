import java.util.ArrayList;
public class Library implements LibraryOperations {
     private ArrayList<Book> books;
     private ArrayList<Student> students;

     public Library(){
        books=new ArrayList<>();
        students=new ArrayList<>();
     }

      public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully");
    }
     public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully");
    }

      public void viewBooks() {

        if (books.isEmpty()) {

            System.out.println("No Books Available");
            return;
        }
        for (Book b : books) {
            b.displayBook();
            System.out.println("------------------");
        }
    }
    public Book findBook(int bookId) {

        for (Book b : books) {

            if (b.getBookId() == bookId) {
                return b;
            }
        }

        return null;
    }
    public Student findStudent(int studentId) {
        for (Student s : students) {
            if (s.id == studentId) {
                return s;
            }
        }
        return null;
    }
    @Override
    public void issueBook(int studentId, int bookId) {

        Student student = findStudent(studentId);

        Book book = findBook(bookId);

        try {

            if (student == null) {
                throw new Exception("Student Not Found");
            }

            if (book == null) {
                throw new Exception("Book Not Found");
            }

            if (!book.isAvailable()) {
                throw new Exception("Book Already Issued");
            }

            if (student.getBorrowedBooks().size() >= 3) {
                throw new Exception("Borrow Limit Exceeded");
            }

            student.borrowBook(bookId);

            book.setAvailable(false);

            System.out.println("Book Issued Successfully");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
     @Override
    public void returnBook(int studentId, int bookId) {

        Student student = findStudent(studentId);

        Book book = findBook(bookId);

        try {

            if (student == null) {
                throw new Exception("Student Not Found");
            }

            if (book == null) {
                throw new Exception("Book Not Found");
            }

            if (!student.getBorrowedBooks().contains(bookId)) {
                throw new Exception("This Book Was Not Borrowed By Student");
            }

            student.returnBook(bookId);

            book.setAvailable(true);

            System.out.println("Book Returned Successfully");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
