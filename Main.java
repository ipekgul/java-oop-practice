public class Mainner {
     
    public static void main(String[] args) {
        Oyuncu yeniOyuncu = new Oyuncu("ipek", 12, 80);
        yeniOyuncu.setName("İpek");
        yeniOyuncu.setLevel(12);
        yeniOyuncu.setHealth(80);
        System.out.println("benim adım " + yeniOyuncu.getName());
        System.out.println("benim seviyem " + yeniOyuncu.getLevel());
        System.out.println("benim sağlığım " + yeniOyuncu.getHealth());
    }
    
}
