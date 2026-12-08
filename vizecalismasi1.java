public class Book{

    private String tittle;
    private String author;
    private boolean borrowed;

    public Book(String tittle,String author) {
        this.tittle=tittle;
        this.author=author;
    }

    public String getTittle() {
        return tittle;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return this.borrowed;
    }

    public boolean borrow() {
        if(!isBorrowed()) { // borrow edilebilir durumda
            this.borrowed=true;
            System.out.println(this.tittle + "adlı kitap ödünç verildi");
            return true;
        }

        else {
            System.out.println("bu kitap müsait değil");
            return false;
        }
    }

    public void returnBook() {
        if(isBorrowed()) {
            this.borrowed=false;
             System.out.println(this.tittle + "adlı kitap geri verildi");
        }
        else{
            System.out.println("kitap geri verilemez çünkü ödünç alınmamış");
        }
    }

}
public class Library{

    private String name;
    private Book[] books;
    private int count;

    Library(String name, int capacity) {
        this.name=name;
        this.count=0;
        this.books=new Book[capacity];
    }

    public int getCount() {
        return count;
    }  
    
    public boolean addBook(Book book) {
        if(count<this.books.length) { // eklenecek yer var
                this.books[count]=book;
                count++;
                return true;
        }

        else return false; // eklenecek yer yokmuş
    }

    public Book findBook(String tittle){
        int i=0;
        while(i<count && !books[i].tittle.equalsIgnoreCase(tittle)) {
            i++;
        }
        if(books[i].getTittle().equalsIgnoreCase(book)) return books[i];

        else return null;
    }

    public boolean borrowBook(String tittle){
        Book tmp=findBook(tittle);

        if(tmp!=null) {
            return tmp.borrow();

        }

        else return false;
    }

    public void listAvaliable(){
        int i;
        System.out.println("ödünç verilmemiş kitaplar:");
        for(i=0;i<count;i++) {
            if(!books[i].isBorrowed()) {
                System.out.println(books[i].getTittle());
            }
        }
    }

}