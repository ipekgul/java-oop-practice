import java.util.ArrayList;
import java.util.LinkedList;

class Book {
    private String id;
    private String title;
    private int pageCount;
    private boolean borrowed;

    public Book(String id, String title, int pageCount) {
        this.id = id;
        this.title = title;
        this.pageCount = pageCount;
        this.borrowed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    @Override
    public String toString() {
        String status = borrowed ? "Borrowed" : "Available";

        return id + " | " + title
            + " | " + pageCount + " pages"
            + " | " + status;
    }
}


public class Library {
    private int capacity;
    private int serialCounter;

    private ArrayList<Book> books;

    // Kitap bekleyen kişilerin adları tutulur.
    // İlk eleman, sıradaki ilk kişidir.
    private LinkedList<String> waitingQueue;

    // İşlem açıklamaları tutulur.
    // En yeni işlem en başta olmalıdır.
    private LinkedList<String> history;

    public Library(int capacity) {
        this.capacity = capacity;
        this.serialCounter = 100;
        this.books = new ArrayList<>();
        this.waitingQueue = new LinkedList<>();
        this.history = new LinkedList<>();
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Book createBook(String tittle,int pageCount){
        String id="B-"+serialCounter;

        Book b= new Book(id,tittle,pageCount);
        serialCounter++;

        return b;
    }
    /*
     * 1) createBook
     *
     * Güncel serialCounter ile bir kitap oluştur.
     * ID formatı: "B-" + serialCounter
     * Örneğin ilk kitap: B-100
     *
     * Sonra serialCounter değerini 1 artır.
     * Oluşturulan kitabı döndür.
     *
     * Bu metot kitabı books listesine EKLEMEZ.
     */
    public Book createBook(String title, int pageCount) {
        // TODO
        return null;
    }


    /*
     * 2) findById
     *
     * Verilen ID'ye sahip kitabı döndür.
     * Bulunamazsa null döndür.
     */
    public Book findById(String id) {

        for(Book b: books) {
            if(b.getId().equals(id)){
                return b;
            }
        }
        return null;
    }


    /*
     * 3) addBook
     *
     * Kitap sayısı kapasiteye ulaşmışsa false döndür.
     * Aynı ID'li bir kitap zaten varsa false döndür.
     *
     * Aksi halde kitabı books listesine ekle,
     * geçmişe "Added: <id>" kaydını ekle ve true döndür.
     *
     * Geçmişin en yeni kaydı en başta olmalı.
     * Parametrenin null gelmeyeceğini varsayabilirsin.
     */
    public boolean addBook(Book book) {
    
        
        return false;
    }


    /*
     * 4) countAvailableBooks
     *
     * Ödünç alınmamış kitapların sayısını döndür.
     */
    public int countAvailableBooks() {
        // TODO
        return 0;
    }


    public Book findLongestAvailableBook() {
        Book longest = null;
        for (Book book : books) {
            if (!book.isBorrowed() && (longest == null || book.getPageCount() > longest.getPageCount())) {
                longest = book;
            }
        }
        return longest;
    }


    /*
     * 6) getAvailableBooks
     *
     * YENİ bir ArrayList oluştur.
     * Ödünç alınmamış kitapları bu listeye ekle.
     * Oluşturduğun listeyi döndür.
     *
     * books listesinden hiçbir kitap silinmeyecek.
     * Yeni Book nesneleri oluşturmana gerek yok.
     */
    public ArrayList<Book> getAvailableBooks() {
        // TODO
        return null;
    }


    /*
     * 7) borrowBook
     *
     * Kitap bulunamazsa false döndür.
     * Kitap zaten ödünç alınmışsa false döndür.
     *
     * Aksi halde:
     * - Kitabı ödünç alınmış olarak işaretle.
     * - Geçmişe "Borrowed: <id>" ekle.
     * - true döndür.
     *
     * Kitap books listesinden silinmeyecek.
     */
    public boolean borrowBook(String id) {
        // TODO
        return false;
    }


    /*
     * 8) joinWaitingQueue
     *
     * Kişi zaten bekleme sırasında varsa false döndür.
     *
     * Yoksa kişiyi sıranın SONUNA ekle
     * ve true döndür.
     *
     * İsimleri equals ile karşılaştır.
     * İsimlerin null gelmeyeceğini varsay.
     *
     * Bu metotta geçmiş kaydı istenmiyor.
     */
    public boolean joinWaitingQueue(String name) {
        // TODO
        return false;
    }


    /*
     * 9) giveBookToNextPerson
     *
     * Verilen ID'li kitap:
     * - Bulunamazsa veya
     * - Zaten ödünç alınmışsa veya
     * - Bekleme sırası boşsa
     * null döndür. Hiçbir listeyi veya kitabı değiştirme.
     *
     * İşlem yapılabiliyorsa:
     * - Sıranın İLK kişisini sıradan çıkar.
     * - Kitabı ödünç alınmış olarak işaretle.
     * - Geçmişe "Assigned: <id> to <name>" ekle.
     * - Kitabı alan kişinin adını döndür.
     */
    public String giveBookToNextPerson(String id) {
        // TODO
        return null;
    }


    /*
     * 10) returnBook
     *
     * Kitap bulunamazsa false döndür.
     * Kitap zaten uygunsa false döndür.
     *
     * Aksi halde:
     * - Kitabı uygun hale getir.
     * - Geçmişe "Returned: <id>" ekle.
     * - Bekleyen kişi varsa aynı kitabı sıranın ilk
     *   kişisine ver: giveBookToNextPerson metodunu kullan.
     * - true döndür.
     *
     * Bekleyen yoksa kitap uygun olarak kalır.
     * Bu metot başarılı İADEYİ bildirdiği için,
     * kitap tekrar ödünç verilse de true döndürür.
     */
    public boolean returnBook(String id) {
        // TODO
        return false;
    }


    /*
     * 11) removeBook
     *
     * Kitap bulunamazsa false döndür.
     * Kitap ödünç alınmışsa false döndür.
     *
     * Aksi halde kitabı books listesinden çıkar,
     * geçmişe "Removed: <id>" ekle ve true döndür.
     *
     * Önce findById ile nesneyi bulabilirsin.
     */
    public boolean removeBook(String id) {
        // TODO
        return false;
    }


    /*
     * 12) printWaitingQueue
     *
     * Sıra boşsa yalnızca:
     * Waiting queue is empty.
     *
     * Doluysa örneğin:
     * 1. Ipek
     * 2. Deniz
     * 3. Ece
     *
     * Listeyi değiştirme.
     */
    public void printWaitingQueue() {
        // TODO
    }


    /*
     * 13) printRecentHistory
     *
     * En yeni limit adet kaydı yazdır.
     * Kayıt sayısı limit'ten azsa hepsini yazdır.
     * limit <= 0 ise hiçbir şey yazdırma.
     *
     * Her kaydın başına "- " koy.
     * Geçmişten kayıt SİLME.
     *
     * Örneğin limit = 2:
     * - Borrowed: B-101
     * - Added: B-101
     */
    public void printRecentHistory(int limit) {
        // TODO
    }
}