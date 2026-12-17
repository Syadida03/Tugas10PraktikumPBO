package TugasPraktikumPBO_P10;
class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Penambahan Getter dan Setter pada superclass Produk
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + getJudul() + ", Penulis: " + getPenulis();
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        // Memanfaatkan getJudul() dan getPenulis() dari superclass
        return "Komik | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        //  Memanfaatkan getJudul() dan getPenulis() dari superclass
        return "Games | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Waktu Main: " + waktuMain + " jam";
    }
}
public class Main_No5 {
    public static void main(String[] args) {
        Komik komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "Uncharted", "Neil Druckmann");

        //Mengubah nilai property menggunakan method setter
        komik.setJudul("Naruto Shippuden");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}