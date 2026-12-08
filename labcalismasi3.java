import java.util.ArrayList;

class Book {
    private String title;
    private int pageCount;
    private boolean borrowed;

    public Book(String title, int pageCount, boolean borrowed) {
        this.title = title;
        this.pageCount = pageCount;
        this.borrowed = borrowed;
    }

    public String getTitle() {
        return title;
    }

    public int getPageCount() {
        return pageCount;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    // 1. SEN YAZ
    public int countAvailableBooks() {
        int count=0;
        for(Book book:books) {
            if(book.isBorrowed()==false) {
                count++;
            }
        }
        return count;
    }

    // 2. SEN YAZ
    public Book findLongestAvailableBook() {
        int max_page=0;
        Book longest_book=null; // method içinde ilk değer atamak zorundasın class içinde otomatik null atar
        for(Book book: books) {
            if(!isBorrowed() && book.getPageCount()>max_page){
                max_page=book.getPageCount();
                longest_book=book;
            }
        }

        return longest_book;
    }

    // 3. SEN YAZ
    public boolean borrowBook(String title) {
        for(Book book: books) {
            if(!book.isBorrowed() &&  book.getTittle().equals(tittle)){
                book.borrowed=true;
                return true;
            }
        }
        return false;
    }
}
