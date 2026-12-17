package TugasPraktikumPBO_P10;
// Ditambahkan 'abstract' sehingga Produk menjadi abstract class
abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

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

    // Diubah menjadi abstract method (tanpa body, wajib di-override subclass)
    public abstract String getInfoProduk();
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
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
        return "Games | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Waktu Main: " + waktuMain + " jam";
    }
}
public class Main_No6 {
    public static void main(String[] args) {
        // Tipe referensi abstract class Produk; tidak bisa 'new Produk(...)'
        Produk komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Produk game = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}


