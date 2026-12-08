public class Book {
    private String title;
    private int pageCount;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title=title;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount=pageCount;
    }
// constructor metodu
    public Book(String title, int page Count) {
        this.title=title;
        this.pageCount=pageCount;
    }

}

class Student {
    private String name;
    private boolean isBookBorrowed=0;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name=name;
    }
// boolean da getter bu şekildeymiş
    public boolean isBookBorrowed() {
        return isBookBorrowed;
    }

    public void setBookBorrowed(boolean isBookBorrowed) {
        this.isBookBorrowed=isBookBorrowed;
    }

    public Student(String name, boolean isBookBorrowed) {
        this.name=name;
        this.isBookBorrowed=isBookBorrowed;
    }


}

void borrowBook(Student s1, Book book) {
    if (s1!=null && book !=null) {
        s1.isBookBorrowed=true;
        s1.Book=book;
    } 
}

void displayStudentInfo(Student s1) {
    if (s1!=null) {
        System.out.println("Student Name: " + s1.getName()+ " and Book Borrowed: " + s1.getBookBorrowed());
    }
}

