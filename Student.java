// AŞAMA 1 — Sınıf ve nesne temelleri
// SORU 1: Student sınıfını oluştur ve name adında String türünde private bir alan tanımla.
// Kodunu bu açıklamanın altına kendin yaz.
public class Student {
    private String name;

    // SORU 2: Student sınıfına private int türünde age alanı ekle.
    // Ardından name ve age parametrelerini alan bir constructor yaz.
    // Constructor içinde this kullanarak iki parametreyi ilgili alanlara ata.
    // Son olarak name ve age değerlerini ayrı ayrı döndüren getter metotları yaz.
    // İpucu: Görevini yaklaşık 5-10 satır kodla tamamlamayı dene.


    private int age;

    // getter methodları
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;

    }

    // SORU 3: Student sınıfına name ve age alanlarını güncelleyen iki setter metodu ekle.
    // Setter metotları değer döndürmesin; verilen değeri ilgili alana atamak için this kullan.
    // Ardından aşağıda Main adında bir sınıf oluştur ve içine main metodunu yaz.
    // main metodunda adı "Ada", yaşı 20 olan bir Student nesnesi oluştur.
    // Nesnenin adını "Ece", yaşını 21 olarak setter metotlarıyla güncelle.
    // Son olarak nesnenin güncel adını ve yaşını getter metotlarıyla ayrı ayrı ekrana yazdır.
    // Bu görevde constructor, nesne oluşturma, setter, getter ve System.out.println kullanacaksın.
    // consturctor method class ile aynı isimde olmak zorunda!!
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void main(String[] args) {

        Student student = new Student("Ada", 20);
        student.setName("Ece");
        student.setAge(21);
        System.out.println(student.getName());
        System.out.println(student.getAge());
    }
}

// AŞAMA 4'E GEÇİŞ — ArrayList ile öğrenci listesi
// SORU 4: Dosyanın en üstüne ArrayList kullanmak için gereken import satırını ekle.
// StudentArrayListPractice adında yeni bir sınıf oluştur ve içine main metodunu yaz.
// main metodunda Student nesnelerini tutacak bir ArrayList oluştur.
// Listeye constructor kullanarak en az 3 farklı Student nesnesi ekle.
// Bir for döngüsüyle listedeki her öğrencinin adını ve yaşını ekrana yazdır.
// Döngü bittikten sonra listedeki toplam öğrenci sayısını yazdır.
// Mevcut Student sınıfını kullan; yeni bir öğrenci sınıfı oluşturma.
// Tamamlayınca kodun ne yaptığını kendi cümlelerinle de açıkla.

import java.util.ArrayList;
boolean found=false;

class StudentArrayListPractice {
    public static void main(String[] args) {

ArrayList<Student> studentList = new ArrayList<>();

studentList.add(new Student("Ali", 18));
studentList.add(new Student("Ayşe", 19));
studentList.add(new Student("Mehmet", 20));

for(int i=0;i<studentList.size();i++) {
    System.out.println("benim ismim: " + studentList.get(i).getName() + ", yaşım: " + studentList.get(i).getAge());
        if(studentList.get(i).getName().equals("Ayşe")){
            found=true;
            System.out.println("ismi:Ayşe yaşı:" +studentList.get(i).getAge());
            

        }

}

if(found==false){
    
    System.out.println("Ayşe isimli öğrenci bulunamadı.");
}


System.out.println("Toplam öğrenci sayısı: " + studentList.size());

 }

}

// SORU 5: Önce import satırını dosyanın en üstüne, tüm class tanımlarından önce taşı.
// Ardından aşağıdaki arama işlemini StudentArrayListPractice sınıfındaki main metoduna ekle.
// Aramayı, mevcut öğrencileri ekleyip listelediğin koddan sonra yap.
// "Ayşe" adını studentList içinde arayan bir döngü yaz.
// Ad eşleşince öğrencinin adını ve yaşını yazdır; ayrıca bulundu bilgisini tut.
// Döngü tamamlandıktan sonra öğrenci bulunmadıysa uygun bir mesaj yazdır.
// Aramayı tamamladıktan sonra şunu da açıkla: Bulundu bilgisini neden döngüden önce
// başlangıç değeriyle oluşturmak gerekir?

